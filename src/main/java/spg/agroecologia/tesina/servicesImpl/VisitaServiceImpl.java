package spg.agroecologia.tesina.servicesImpl;

import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import spg.agroecologia.tesina.dtos.requests.VisitaDTO;
import spg.agroecologia.tesina.dtos.responses.QuintaResponse;
import spg.agroecologia.tesina.dtos.responses.VisitaResponse;
import spg.agroecologia.tesina.entities.ImagenQuinta;
import spg.agroecologia.tesina.entities.ImagenVisita;
import spg.agroecologia.tesina.entities.Parametro;
import spg.agroecologia.tesina.entities.Visita;
import spg.agroecologia.tesina.entities.VisitaParametro;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.mappers.QuintaResponseToQuinta;
import spg.agroecologia.tesina.mappers.VisitaToVisitaResponse;
import spg.agroecologia.tesina.repositories.QuintaRepository;
import spg.agroecologia.tesina.repositories.VisitaRepository;
import spg.agroecologia.tesina.services.ImagenVisitaService;
import spg.agroecologia.tesina.services.ParametroService;
import spg.agroecologia.tesina.services.QuintaService;
import spg.agroecologia.tesina.services.VisitaService;

@Service
public class VisitaServiceImpl implements VisitaService {

	@Autowired
	private VisitaRepository repository;

	@Autowired
	private ParametroService parametroService;

	@Autowired
	private QuintaService quintaService;

	@Autowired
	private QuintaResponseToQuinta responseToQuinta;

	@Autowired
	private VisitaToVisitaResponse mapVisitaToVisitaResponse;

	@Autowired
	private ImagenVisitaService imagenVisitaService;
	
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
		visita.setFechaVisita(visitaDTO.getFechaVisita());
		visita.setQuinta(this.responseToQuinta.map(quintaResponse));
		visita.setFechaCreacion(OffsetDateTime.now());
		visita.setFechaActualizacion(OffsetDateTime.now());
		visita.setUsuarioOperacion(visitaDTO.getUsuarioOperacion());
		visita.setIntegrantes(visitaDTO.getIntegrantes());
		visita.setComentarioImagenes(visitaDTO.getComentarioImagenes());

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
		List<ImagenVisita> imagenes = new ArrayList<>();
		if (files != null) {
			files.stream().forEach(file -> {
				ImagenVisita imagen = new ImagenVisita();
				try {
					imagen.setNombre(file.getName());
					imagen.setType(file.getContentType());
					imagen.setVisita(visita);
					imagen.setSize(file.getSize());
					imagen.setContenido(file.getBytes());
				} catch (IOException e) {
					e.printStackTrace();
				}
				imagenes.add(imagen);
			});
		}
		visita.setImagenes(imagenes);
		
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
	public VisitaResponse updateVisita(VisitaResponse visitaResponse, VisitaDTO visitaDTO, List<MultipartFile> files) {
		Visita visita = new Visita();
		visita.setId(visitaResponse.getId());
		visita.setFechaVisita(visitaDTO.getFechaVisita());
		visita.setQuinta(this.responseToQuinta.map(visitaResponse.getQuintaResponse()));
		visita.setFechaActualizacion(OffsetDateTime.now());
		visita.setUsuarioOperacion(visitaDTO.getUsuarioOperacion());
		visita.setIntegrantes(visitaDTO.getIntegrantes());
		visita.setFechaCreacion(visitaResponse.getFechaCreacion());
		visita.setComentarioImagenes(visitaDTO.getComentarioImagenes());
		
		// Acá carga en la visita las imagenes que ya tenia previamente
		List<ImagenVisita> imagenesVisita = new ArrayList<>();
		if (visitaResponse.getImagenes() != null) {
			visitaResponse.getImagenes().stream().forEach(imagen -> {
				try {
					ImagenVisita im = imagenVisitaService.getImagenById(imagen.getId());
					imagenesVisita.add(im);
				} catch (ResourceNotFoundExc e) {
					e.printStackTrace();
				}
			});
		}		
		visita.setImagenes(imagenesVisita);
		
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
		
		// Si vienen imagenes nuevas, las reemplaza en la visita
		List<ImagenVisita> imagenes = new ArrayList<>();
		if (files != null) {
			files.stream().forEach(file -> {
				ImagenVisita imagen = new ImagenVisita();
				try {
					imagen.setNombre(file.getName());
					imagen.setType(file.getContentType());
					imagen.setVisita(visita);
					imagen.setSize(file.getSize());
					imagen.setContenido(file.getBytes());
				} catch (IOException e) {
					e.printStackTrace();
				}
				imagenes.add(imagen);
			});
			visita.setImagenes(imagenes);
		}
	
		Visita visitaGuardada = this.repository.save(visita);
		this.quintaService.modificarFechaUltimaVisita(visitaGuardada.getQuinta().getId(), visitaGuardada.getFechaVisita());
		return this.mapVisitaToVisitaResponse.map(visitaGuardada);
	}



}
