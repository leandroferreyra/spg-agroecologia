package spg.agroecologia.tesina.services.implementation;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.dtos.requests.VisitaDTO;
import spg.agroecologia.tesina.dtos.requests.VisitaParametroDTO;
import spg.agroecologia.tesina.dtos.responses.QuintaResponse;
import spg.agroecologia.tesina.dtos.responses.VisitaResponse;
import spg.agroecologia.tesina.entities.Parametro;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.entities.Visita;
import spg.agroecologia.tesina.entities.VisitaParametro;
import spg.agroecologia.tesina.enums.EstadoVisita;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.mappers.QuintaResponseToQuinta;
import spg.agroecologia.tesina.mappers.VisitaToVisitaResponse;
import spg.agroecologia.tesina.repositories.UsuarioRepository;
import spg.agroecologia.tesina.repositories.VisitaRepository;
import spg.agroecologia.tesina.security.jwt.JwtProvider;
import spg.agroecologia.tesina.security.model.UsuarioPrincipal;
import spg.agroecologia.tesina.services.ParametroService;
import spg.agroecologia.tesina.services.QuintaService;
import spg.agroecologia.tesina.services.UsuarioService;
import spg.agroecologia.tesina.services.VisitaService;

@Slf4j
@RequiredArgsConstructor
@Service
public class VisitaServiceImpl implements VisitaService {

	private final VisitaRepository repository;
	private final ParametroService parametroService;
	private final QuintaService quintaService;
	private final QuintaResponseToQuinta responseToQuinta;
	private final VisitaToVisitaResponse mapVisitaToVisitaResponse;
	private final UsuarioRepository usuarioRepository;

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
	public VisitaResponse save(VisitaDTO visitaDTO) throws ResourceNotFoundExc {
		QuintaResponse quintaResponse = this.quintaService.getQuinta(visitaDTO.getQuintaId().longValue());
		Visita visita = new Visita();
		visita.setFechaCreacion(LocalDate.now());
		visita.setFechaVisita(visitaDTO.getFechaVisita());
		visita.setFechaActualizacion(LocalDate.now());
		visita.setQuinta(this.responseToQuinta.map(quintaResponse));
		
		UsuarioPrincipal usuarioLogueado = (UsuarioPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		visita.setUsuarioOperacion(usuarioLogueado.getEmail());

		List<Usuario> integrantes = new ArrayList<>();
		for (Integer id : visitaDTO.getIntegrantes()) {
			Optional<Usuario> integrante = this.usuarioRepository.findById(id.longValue());
			if (!integrante.isPresent()) {
				throw new ResourceNotFoundExc("Usuario no encontrado.");
			}
			integrante.get().getVisitas().add(visita);
			integrantes.add(integrante.get());
		}
		visita.setIntegrantes(integrantes);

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

		visita.setImagenes(Collections.emptyList());
		visita.setComentarios(visitaDTO.getComentarios());
		visita.setEstado(EstadoVisita.ABIERTA);
		Visita visitaGuardada = this.repository.save(visita);
		this.quintaService.modificarFechaUltimaVisita(visitaGuardada.getQuinta().getId(),
				visitaGuardada.getFechaVisita());
		return this.mapVisitaToVisitaResponse.map(visitaGuardada);
	}

	@Transactional
	@Override
	public void deleteVisitaByID(Long id) throws ResourceNotFoundExc {
		Optional<Visita> opt = this.repository.findById(id);
		if (!opt.isPresent()) {
			throw new ResourceNotFoundExc("No se encontró la visita con id " + id);
		}
		// Si es la única visita de la quinta, se setea en NULL la fecha última visita
		// para esa quinta
		if (opt.get().getQuinta().getVisitas().size() == 1) {
			this.quintaService.modificarFechaUltimaVisita(opt.get().getQuinta().getId(), null);
		}
		List<Usuario> integrantes = opt.get().getIntegrantes();
		integrantes.forEach(usuario -> usuario.getVisitas().remove(opt.get()));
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
	public VisitaResponse updateVisita(Visita visita, VisitaDTO visitaDTO) throws BadRequestExc, ResourceNotFoundExc {

		if (EstadoVisita.CERRADA.equals(visita.getEstado())) {
			throw new BadRequestExc("La visita ya se encuentra cerrada");
		}

		UsuarioPrincipal usuarioLogueado = (UsuarioPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean esAdmin = usuarioLogueado.getAuthorities().stream()
				.anyMatch(authority -> "ROLE_ADMIN".equals(authority.getAuthority()));

		// Un usuario no admin solo puede editar la visita si es integrante de la misma.
		if (!esAdmin) {
			boolean esIntegrante = visita.getIntegrantes() != null && visita.getIntegrantes().stream()
					.anyMatch(usuario -> usuario.getEmail().equalsIgnoreCase(usuarioLogueado.getEmail()));
			if (!esIntegrante) {
				throw new BadRequestExc("Solo los integrantes de la visita pueden editarla");
			}
		}

		visita.setFechaActualizacion(LocalDate.now());
		visita.setComentarios(visitaDTO.getComentarios());
		visita.setUsuarioOperacion(usuarioLogueado.getEmail());

		// Solo el admin puede manipular integrantes y fecha de visita.
		if (esAdmin) {
			visita.setFechaVisita(visitaDTO.getFechaVisita() == null ? visita.getFechaVisita() : visitaDTO.getFechaVisita()); // Esto es por si desde el swagger mandan null
		}

		if (esAdmin && visitaDTO.getIntegrantes() != null) {
			if (visita.getIntegrantes() != null) {
				visita.getIntegrantes().forEach(usuario -> usuario.getVisitas().remove(visita));
				visita.getIntegrantes().clear();
			} else {
				visita.setIntegrantes(new ArrayList<>());
			}
			for (Integer id : visitaDTO.getIntegrantes()) {
				Optional<Usuario> integrante = this.usuarioRepository.findById(id.longValue());
				if (!integrante.isPresent()) {
					throw new ResourceNotFoundExc("Usuario no encontrado");
				}
				integrante.get().getVisitas().add(visita);
				visita.getIntegrantes().add(integrante.get());
			}
		}

		// Actualiza los parametros
		List<VisitaParametroDTO> parametrosDTO = visitaDTO.getParametros();
		for (VisitaParametroDTO parametroDTO : parametrosDTO) {
			Long parametroId = parametroDTO.getParametroId().longValue();

			// Buscar el parámetro en la lista existente por ID
			Optional<VisitaParametro> parametroOptional = visita.getParametros().stream()
					.filter(parametro -> parametro.getParametro().getId().equals(parametroId)).findFirst();

			if (parametroOptional.isPresent()) {
				VisitaParametro parametro = parametroOptional.get();
				parametro.setCumple(parametroDTO.isCumple());
				parametro.setSugerencias(parametroDTO.getSugerencias());
				parametro.setComentarios(parametroDTO.getComentarios());
				parametro.setAspiracionesFamiliares(parametroDTO.getAspiracionesFamiliares());
			}
		}

		visita.getQuinta().setFechaUltimaVisita(visita.getFechaVisita());
		Visita visitaGuardada = this.repository.save(visita);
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

	@Override
	public VisitaResponse cerrarVisita(Long id) throws ResourceNotFoundExc, BadRequestExc {
		if (id == null) {
			log.error("El parámetro 'ID' es obligatorio.");
			throw new BadRequestExc("El parámetro 'ID' es obligatorio.");
		}
		Visita visita = this.get(id);
		visita.setFechaActualizacion(LocalDate.now());
		visita.setEstado(EstadoVisita.CERRADA);
		UsuarioPrincipal usuarioLogueado = (UsuarioPrincipal) SecurityContextHolder.getContext().getAuthentication()
				.getPrincipal();
		visita.setUsuarioOperacion(usuarioLogueado.getEmail());
		Visita visitaGuardada = this.repository.save(visita);
		return this.mapVisitaToVisitaResponse.map(visitaGuardada);
	}

}
