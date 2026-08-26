package spg.agroecologia.tesina.services.implementation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import spg.agroecologia.tesina.dtos.requests.VisitaDTO;
import spg.agroecologia.tesina.dtos.requests.VisitaParametroDTO;
import spg.agroecologia.tesina.dtos.responses.QuintaResponse;
import spg.agroecologia.tesina.dtos.responses.VisitaResponse;
import spg.agroecologia.tesina.entities.Parametro;
import spg.agroecologia.tesina.entities.Quinta;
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
import spg.agroecologia.tesina.security.model.UsuarioPrincipal;
import spg.agroecologia.tesina.services.ParametroService;
import spg.agroecologia.tesina.services.QuintaService;

@ExtendWith(MockitoExtension.class)
class VisitaServiceImplTest {

	@Mock
	private VisitaRepository repository;

	@Mock
	private ParametroService parametroService;

	@Mock
	private QuintaService quintaService;

	@Mock
	private QuintaResponseToQuinta responseToQuinta;

	@Mock
	private VisitaToVisitaResponse mapVisitaToVisitaResponse;

	@Mock
	private UsuarioRepository usuarioRepository;

	@InjectMocks
	private VisitaServiceImpl service;

	@BeforeEach
	void setUpSecurityContext() {
		UsuarioPrincipal principal = new UsuarioPrincipal("Juan", "juan@test.com", "hash", Collections.emptyList());
		Authentication authentication = mock(Authentication.class);
		lenient().when(authentication.getPrincipal()).thenReturn(principal);
		SecurityContext securityContext = mock(SecurityContext.class);
		lenient().when(securityContext.getAuthentication()).thenReturn(authentication);
		SecurityContextHolder.setContext(securityContext);
	}

	@AfterEach
	void limpiarSecurityContext() {
		SecurityContextHolder.clearContext();
	}

	private Visita visita(Long id, EstadoVisita estado) {
		Visita v = new Visita();
		v.setId(id);
		v.setEstado(estado);
		v.setIntegrantes(new ArrayList<>());
		v.setParametros(new ArrayList<>());
		return v;
	}

	private Quinta quinta(Long id) {
		Quinta q = new Quinta();
		q.setId(id);
		q.setVisitas(new ArrayList<>());
		return q;
	}

	@Test
	void getVisitasDevuelveTodasMapeadas() {
		when(repository.findAll()).thenReturn(Arrays.asList(visita(1L, EstadoVisita.ABIERTA)));
		when(mapVisitaToVisitaResponse.map(any(Visita.class))).thenReturn(VisitaResponse.builder().id(1L).build());

		List<VisitaResponse> resultado = service.getVisitas();

		assertThat(resultado).hasSize(1);
	}

	@Test
	void getVisitaDevuelveLaVisitaSiExiste() throws ResourceNotFoundExc {
		when(repository.findById(1L)).thenReturn(Optional.of(visita(1L, EstadoVisita.ABIERTA)));
		when(mapVisitaToVisitaResponse.map(any(Visita.class))).thenReturn(VisitaResponse.builder().id(1L).build());

		assertThat(service.getVisita(1L).getId()).isEqualTo(1L);
	}

	@Test
	void getVisitaLanzaExcepcionSiNoExiste() {
		when(repository.findById(1L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> service.getVisita(1L)).isInstanceOf(ResourceNotFoundExc.class);
	}

	@Test
	void saveCreaLaVisitaConIntegrantesYParametros() throws ResourceNotFoundExc {
		VisitaDTO dto = VisitaDTO.builder()
				.quintaId(1)
				.fechaVisita(LocalDate.now())
				.integrantes(Arrays.asList(10))
				.parametros(Arrays.asList(VisitaParametroDTO.builder().parametroId(20).cumple(true).build()))
				.comentarios("comentario")
				.build();

		QuintaResponse quintaResponse = QuintaResponse.builder().id(1L).build();
		Quinta quintaEntity = quinta(1L);
		when(quintaService.getQuinta(1L)).thenReturn(quintaResponse);
		when(responseToQuinta.map(quintaResponse)).thenReturn(quintaEntity);

		Usuario integrante = new Usuario();
		integrante.setId(10L);
		integrante.setVisitas(new ArrayList<>());
		when(usuarioRepository.findById(10L)).thenReturn(Optional.of(integrante));

		Parametro parametro = new Parametro();
		parametro.setId(20L);
		parametro.setNombre("Compostaje");
		when(parametroService.getById(20L)).thenReturn(parametro);

		when(repository.save(any(Visita.class))).thenAnswer(invocation -> invocation.getArgument(0));
		when(mapVisitaToVisitaResponse.map(any(Visita.class))).thenReturn(VisitaResponse.builder().id(1L).build());

		VisitaResponse resultado = service.save(dto);

		assertThat(resultado.getId()).isEqualTo(1L);
		verify(quintaService).modificarFechaUltimaVisita(1L, dto.getFechaVisita());
	}

	@Test
	void saveLanzaExcepcionSiUnIntegranteNoExiste() throws ResourceNotFoundExc {
		VisitaDTO dto = VisitaDTO.builder()
				.quintaId(1)
				.fechaVisita(LocalDate.now())
				.integrantes(Arrays.asList(999))
				.parametros(new ArrayList<>())
				.comentarios("comentario")
				.build();

		QuintaResponse quintaResponse = QuintaResponse.builder().id(1L).build();
		when(quintaService.getQuinta(1L)).thenReturn(quintaResponse);
		when(responseToQuinta.map(quintaResponse)).thenReturn(quinta(1L));
		when(usuarioRepository.findById(999L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> service.save(dto)).isInstanceOf(ResourceNotFoundExc.class);
		verify(repository, never()).save(any());
	}

	@Test
	void deleteVisitaByIDLanzaExcepcionSiNoExiste() {
		when(repository.findById(1L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> service.deleteVisitaByID(1L)).isInstanceOf(ResourceNotFoundExc.class);
	}

	@Test
	void deleteVisitaByIDLimpiaFechaUltimaVisitaSiEraLaUnica() throws ResourceNotFoundExc {
		Visita v = visita(1L, EstadoVisita.ABIERTA);
		Quinta q = quinta(1L);
		q.setVisitas(Arrays.asList(v));
		v.setQuinta(q);
		when(repository.findById(1L)).thenReturn(Optional.of(v));

		service.deleteVisitaByID(1L);

		verify(quintaService).modificarFechaUltimaVisita(1L, null);
		verify(repository).deleteById(1L);
	}

	@Test
	void getByQuintaIDLanzaExcepcionSiLaQuintaNoExiste() {
		when(quintaService.existsQuintaByID(1L)).thenReturn(false);

		assertThatThrownBy(() -> service.getByQuintaID(1L)).isInstanceOf(ResourceNotFoundExc.class);
	}

	@Test
	void getByQuintaIDDevuelveLasVisitasDeLaQuinta() throws ResourceNotFoundExc {
		when(quintaService.existsQuintaByID(1L)).thenReturn(true);
		when(repository.findByQuintaId(1L)).thenReturn(Arrays.asList(visita(1L, EstadoVisita.ABIERTA)));
		when(mapVisitaToVisitaResponse.map(any(Visita.class))).thenReturn(VisitaResponse.builder().id(1L).build());

		assertThat(service.getByQuintaID(1L)).hasSize(1);
	}

	@Test
	void updateVisitaLanzaExcepcionSiLaVisitaEstaCerrada() {
		Visita v = visita(1L, EstadoVisita.CERRADA);
		VisitaDTO dto = VisitaDTO.builder().parametros(new ArrayList<>()).build();

		assertThatThrownBy(() -> service.updateVisita(v, dto)).isInstanceOf(BadRequestExc.class);
		verify(repository, never()).save(any());
	}

	@Test
	void updateVisitaLanzaExcepcionSiUnIntegranteNuevoNoExiste() {
		Visita v = visita(1L, EstadoVisita.ABIERTA);
		v.setQuinta(quinta(1L));
		when(usuarioRepository.findById(999L)).thenReturn(Optional.empty());

		VisitaDTO dto = VisitaDTO.builder()
				.integrantes(Arrays.asList(999))
				.parametros(new ArrayList<>())
				.build();

		assertThatThrownBy(() -> service.updateVisita(v, dto)).isInstanceOf(ResourceNotFoundExc.class);
		verify(repository, never()).save(any());
	}

	@Test
	void updateVisitaActualizaComentariosIntegrantesYParametros() throws BadRequestExc, ResourceNotFoundExc {
		Quinta q = quinta(1L);
		Visita v = visita(1L, EstadoVisita.ABIERTA);
		v.setQuinta(q);
		v.setFechaVisita(LocalDate.now().minusDays(1));

		Parametro parametro = new Parametro();
		parametro.setId(20L);
		VisitaParametro vp = new VisitaParametro();
		vp.setParametro(parametro);
		v.getParametros().add(vp);

		Usuario nuevoIntegrante = new Usuario();
		nuevoIntegrante.setId(30L);
		nuevoIntegrante.setVisitas(new ArrayList<>());
		when(usuarioRepository.findById(30L)).thenReturn(Optional.of(nuevoIntegrante));

		VisitaDTO dto = VisitaDTO.builder()
				.fechaVisita(LocalDate.now())
				.comentarios("Actualizado")
				.integrantes(Arrays.asList(30))
				.parametros(Arrays.asList(VisitaParametroDTO.builder().parametroId(20).cumple(true).sugerencias("ok").build()))
				.build();

		when(repository.save(v)).thenReturn(v);
		when(mapVisitaToVisitaResponse.map(v)).thenReturn(VisitaResponse.builder().id(1L).build());

		service.updateVisita(v, dto);

		assertThat(v.getComentarios()).isEqualTo("Actualizado");
		assertThat(v.getIntegrantes()).containsExactly(nuevoIntegrante);
		assertThat(vp.isCumple()).isTrue();
		assertThat(vp.getSugerencias()).isEqualTo("ok");
	}

	@Test
	void getDevuelveLaVisitaSiExiste() throws ResourceNotFoundExc {
		Visita v = visita(1L, EstadoVisita.ABIERTA);
		when(repository.findById(1L)).thenReturn(Optional.of(v));

		assertThat(service.get(1L)).isEqualTo(v);
	}

	@Test
	void getLanzaExcepcionSiNoExiste() {
		when(repository.findById(1L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> service.get(1L)).isInstanceOf(ResourceNotFoundExc.class);
	}

	@Test
	void cerrarVisitaLanzaExcepcionSiIdEsNull() {
		assertThatThrownBy(() -> service.cerrarVisita(null)).isInstanceOf(BadRequestExc.class);
	}

	@Test
	void cerrarVisitaCambiaElEstadoACerrada() throws BadRequestExc, ResourceNotFoundExc {
		Visita v = visita(1L, EstadoVisita.ABIERTA);
		when(repository.findById(1L)).thenReturn(Optional.of(v));
		when(repository.save(v)).thenReturn(v);
		when(mapVisitaToVisitaResponse.map(v)).thenReturn(VisitaResponse.builder().id(1L).build());

		service.cerrarVisita(1L);

		assertThat(v.getEstado()).isEqualTo(EstadoVisita.CERRADA);
	}

}
