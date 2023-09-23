package spg.agroecologia.tesina.services.implementation;

import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import lombok.RequiredArgsConstructor;
import spg.agroecologia.tesina.dtos.requests.VisitaDTO;
import spg.agroecologia.tesina.dtos.requests.VisitaParametroDTO;
import spg.agroecologia.tesina.dtos.responses.QuintaResponse;
import spg.agroecologia.tesina.dtos.responses.VisitaResponse;
import spg.agroecologia.tesina.entities.ImagenVisita;
import spg.agroecologia.tesina.entities.Parametro;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.entities.Visita;
import spg.agroecologia.tesina.entities.VisitaParametro;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.mappers.QuintaResponseToQuinta;
import spg.agroecologia.tesina.mappers.VisitaToVisitaResponse;
import spg.agroecologia.tesina.repositories.VisitaRepository;
import spg.agroecologia.tesina.services.ParametroService;
import spg.agroecologia.tesina.services.QuintaService;
import spg.agroecologia.tesina.services.UsuarioService;
import spg.agroecologia.tesina.services.VisitaService;

@RequiredArgsConstructor
@Service
public class VisitaServiceImpl implements VisitaService {

	private final VisitaRepository repository;
	private final ParametroService parametroService;
	private final QuintaService quintaService;
	private final QuintaResponseToQuinta responseToQuinta;
	private final VisitaToVisitaResponse mapVisitaToVisitaResponse;
	private final UsuarioService usuarioService;
	
	@Transactional(readOnly = true)
	@Override
	public List<VisitaResponse> getVisitas() {
		List<Visita> visitas = (List<Visita>) this.repository.findAll();
		return visitas.stream().map(visita -> this.mapVisitaToVisitaResponse.map(visita)).collect(Collectors.toList());
	}
	
	@Transactional(readOnly = true)
	@Override
	public VisitaResponse getVisita(Long id) throws ResourceNotFoundExc {
		Optional<Visita> opt = this.repository.findById(id);
		if (!opt.isPresent()) {
			throw new ResourceNotFoundExc("No se encontró la visita con id " + id);
		}

		return mapVisitaToVisitaResponse.map(opt.get());
	}

	@Transactional
	@Override
	public VisitaResponse save(VisitaDTO visitaDTO, List<MultipartFile> files) throws ResourceNotFoundExc {
		QuintaResponse quintaResponse = this.quintaService.getQuinta(visitaDTO.getQuintaId().longValue());
//		quintaResponse.setFechaUltimaVisita(visitaDTO.getFechaVisita());
		Visita visita = new Visita();
		visita.setFechaCreacion(OffsetDateTime.now());
		visita.setFechaVisita(visitaDTO.getFechaVisita());
		visita.setFechaActualizacion(OffsetDateTime.now());
		visita.setQuinta(this.responseToQuinta.map(quintaResponse));
		visita.setUsuarioOperacion(visitaDTO.getUsuarioOperacion());
		
		List<Usuario> integrantes = new ArrayList<>();
		visitaDTO.getIntegrantes().stream().forEach(id -> {
			try {
				Usuario integrante = this.usuarioService.getUsuario(id.longValue());
				integrante.getVisitas().add(visita);
				integrantes.add(integrante);
			} catch (ResourceNotFoundExc e) {
				e.printStackTrace();
			}
		});
		visita.setIntegrantes(integrantes);
		
//		visita.setComentarioImagenes(visitaDTO.getComentarioImagenes());

		visitaDTO.getParametros().stream().forEach(visitaParametroDTO -> {
			Parametro parametro = parametroService.getById(visitaParametroDTO.getParametroId().longValue());
			VisitaParametro visitaParametro = new VisitaParametro();
			visitaParametro.setNombre(parametro.getNombre());
			visitaParametro.setVisita(visita);
			visitaParametro.setParametro(parametro);
			visitaParametro.setComentarios(visitaParametroDTO.getComentarios());
			visitaParametro.setAspiracionesFamiliares(visitaParametroDTO.getAspiracionesFamiliares());
			visitaParametro.setSugerencias(visitaParametroDTO.getSugerencias());
			visitaParametro.setCumple(visitaParametroDTO.isCumple());
			visita.getParametros().add(visitaParametro);
		});

		// Manejo de imágenes
//		List<ImagenVisita> imagenes = new ArrayList<>();
//		if (files != null) {
//			files.stream().forEach(file -> {
//				ImagenVisita imagen = new ImagenVisita();
//				try {
//					imagen.setNombre(file.getName());
//					imagen.setType(file.getContentType());
//					imagen.setVisita(visita);
//					imagen.setSize(file.getSize());
//					imagen.setContenido(file.getBytes());
//				} catch (IOException e) {
//					e.printStackTrace();
//				}
//				imagenes.add(imagen);
//			});
//		}
//		visita.setImagenes(imagenes);
		Visita visitaGuardada = this.repository.save(visita);
		this.quintaService.modificarFechaUltimaVisita(visitaGuardada.getQuinta().getId(), visitaGuardada.getFechaVisita());
		return this.mapVisitaToVisitaResponse.map(visitaGuardada);
	}

	@Transactional
	@Override
	public void deleteVisitaByID(Long id) throws ResourceNotFoundExc {
		Optional<Visita> opt = this.repository.findById(id);
		if (!opt.isPresent()) {
			throw new ResourceNotFoundExc("No se encontró la visita con id " + id);
		}
		// Si es la única visita de la quinta, se setea en NULL la fecha última visita para esa quinta
		if (opt.get().getQuinta().getVisitas().size() == 1) {
			this.quintaService.modificarFechaUltimaVisita(opt.get().getQuinta().getId(), null);
		}
		this.repository.deleteById(id);
	}

	@Transactional(readOnly = true)
	@Override
	public List<VisitaResponse> getByQuintaID(Long quintaId) throws ResourceNotFoundExc {
		if (!quintaService.existsQuintaByID(quintaId)) {
			throw new ResourceNotFoundExc("No existe quinta con ID: " + quintaId);
		}
		List<Visita> visitas = this.repository.findByQuintaId(quintaId);
		return visitas.stream().map(visita -> this.mapVisitaToVisitaResponse.map(visita)).collect(Collectors.toList());
	}

	@Transactional
	@Override
	public VisitaResponse updateVisita(Visita visita, VisitaDTO visitaDTO, List<MultipartFile> files) {
		visita.setFechaActualizacion(OffsetDateTime.now());
		visita.setUsuarioOperacion(visitaDTO.getUsuarioOperacion());
		
		// Solo el admin puede manipular integrantes y fecha de visita.
		visita.setFechaVisita(visitaDTO.getFechaVisita());
		List<Usuario> integrantes = new ArrayList<>();
		visitaDTO.getIntegrantes().stream().forEach(id -> {
			try {
				Usuario integrante = this.usuarioService.getUsuario(id.longValue());
				if (integrante.getVisitas().isEmpty()) {
					integrante.getVisitas().add(visita);
				}
				integrantes.add(integrante);
			} catch (ResourceNotFoundExc e) {
				e.printStackTrace();
			}
		});
		visita.setIntegrantes(integrantes);
		
		visita.setComentarioImagenes(visitaDTO.getComentarioImagenes());
		
		// Actualiza los parametros
        List<VisitaParametroDTO> parametrosDTO = visitaDTO.getParametros();
        for (VisitaParametroDTO parametroDTO : parametrosDTO) {
            Long parametroId = parametroDTO.getParametroId().longValue();
            
            // Buscar el parámetro en la lista existente por ID
            Optional<VisitaParametro> parametroOptional = visita.getParametros().stream()
                    .filter(parametro -> parametro.getParametro().getId().equals(parametroId))
                    .findFirst();
            
            if (parametroOptional.isPresent()) {
                VisitaParametro parametro = parametroOptional.get();
                parametro.setCumple(parametroDTO.isCumple());
                parametro.setSugerencias(parametroDTO.getSugerencias());
                parametro.setComentarios(parametroDTO.getComentarios());
                parametro.setAspiracionesFamiliares(parametroDTO.getAspiracionesFamiliares());
            }
        }
		
		// Si vienen imagenes nuevas, las reemplaza en la visita
		if (files != null) {
			if (visita.getImagenes() != null) {
				visita.getImagenes().clear();
			} else {
				visita.setImagenes(new ArrayList<>());
			}
			files.stream().forEach(file -> {
				ImagenVisita imagen = new ImagenVisita();
				try {
					imagen.setNombre(file.getName());
					imagen.setType(file.getContentType());
					imagen.setVisita(visita);
					imagen.setSize(file.getSize());
					imagen.setContenido(file.getBytes());
					imagen.setVisita(visita);
				} catch (IOException e) {
					e.printStackTrace();
				}
				visita.getImagenes().add(imagen);
			});
		}
		visita.getQuinta().setFechaUltimaVisita(visita.getFechaVisita());
		Visita visitaGuardada = this.repository.save(visita);
//		this.quintaService.modificarFechaUltimaVisita(visitaGuardada.getQuinta().getId(), visitaGuardada.getFechaVisita());
		return this.mapVisitaToVisitaResponse.map(visitaGuardada);
	}

	@Transactional(readOnly = true)
	@Override
	public Visita get(Long id) throws ResourceNotFoundExc {
		Optional<Visita> optVisita = this.repository.findById(id);
		if (!optVisita.isPresent()) {
			throw new ResourceNotFoundExc("No se encontró visita con id " + id);
		}
		return optVisita.get();
	}

}
