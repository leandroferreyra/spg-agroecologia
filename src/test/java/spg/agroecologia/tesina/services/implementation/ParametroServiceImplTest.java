package spg.agroecologia.tesina.services.implementation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import spg.agroecologia.tesina.dtos.requests.ParametroDTO;
import spg.agroecologia.tesina.dtos.responses.ParametroResponse;
import spg.agroecologia.tesina.entities.Parametro;
import spg.agroecologia.tesina.entities.PrincipioAgroecologico;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.mappers.ParametroDTOToParametro;
import spg.agroecologia.tesina.mappers.ParametroToParametroResponse;
import spg.agroecologia.tesina.repositories.ParametroRepository;
import spg.agroecologia.tesina.repositories.PrincipioAgroecologicoRepository;
import spg.agroecologia.tesina.validations.ParametroValidation;

@ExtendWith(MockitoExtension.class)
class ParametroServiceImplTest {

	@Mock
	private ParametroRepository repository;

	@Mock
	private ParametroDTOToParametro mapper;

	@Mock
	private ParametroValidation parametroValidation;

	@Mock
	private ParametroToParametroResponse mapParametroToParametroResponse;

	@Mock
	private PrincipioAgroecologicoRepository principioAgroecologicoRepository;

	@InjectMocks
	private ParametroServiceImpl service;

	private PrincipioAgroecologico principio(Long id) {
		PrincipioAgroecologico p = new PrincipioAgroecologico();
		p.setId(id);
		p.setNombre("Suelo");
		p.setHabilitado(true);
		return p;
	}

	private Parametro parametro(Long id, String nombre, boolean habilitado, PrincipioAgroecologico principio) {
		Parametro p = new Parametro();
		p.setId(id);
		p.setNombre(nombre);
		p.setHabilitado(habilitado);
		p.setPrincipioAgroecologico(principio);
		return p;
	}

	@Test
	void guardarParametroLanzaExcepcionSiNombreEsBlank() {
		ParametroDTO dto = ParametroDTO.builder().nombre(" ").principioAgroecologico(1).build();

		assertThatThrownBy(() -> service.guardarParametro(dto)).isInstanceOf(BadRequestExc.class);
	}

	@Test
	void guardarParametroLanzaExcepcionSiPrincipioNoExiste() {
		ParametroDTO dto = ParametroDTO.builder().nombre("Compostaje").principioAgroecologico(1).build();
		when(principioAgroecologicoRepository.findById(1L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> service.guardarParametro(dto)).isInstanceOf(ResourceNotFoundExc.class);
	}

	@Test
	void guardarParametroLanzaExcepcionSiYaExisteParaEsePrincipio() {
		ParametroDTO dto = ParametroDTO.builder().nombre("Compostaje").principioAgroecologico(1).build();
		PrincipioAgroecologico principio = principio(1L);
		when(principioAgroecologicoRepository.findById(1L)).thenReturn(Optional.of(principio));
		when(repository.findByNombreAndPrincipioAgroecologico("Compostaje", principio))
				.thenReturn(Optional.of(parametro(5L, "Compostaje", true, principio)));

		assertThatThrownBy(() -> service.guardarParametro(dto)).isInstanceOf(BadRequestExc.class);
		verify(repository, never()).save(any());
	}

	@Test
	void guardarParametroGuardaSiEsValido() throws BadRequestExc, ResourceNotFoundExc {
		ParametroDTO dto = ParametroDTO.builder().nombre("Compostaje").principioAgroecologico(1).build();
		PrincipioAgroecologico principio = principio(1L);
		Parametro nuevo = parametro(null, "Compostaje", true, principio);
		Parametro guardado = parametro(10L, "Compostaje", true, principio);
		when(principioAgroecologicoRepository.findById(1L)).thenReturn(Optional.of(principio));
		when(repository.findByNombreAndPrincipioAgroecologico("Compostaje", principio)).thenReturn(Optional.empty());
		when(mapper.map(dto)).thenReturn(nuevo);
		when(repository.save(nuevo)).thenReturn(guardado);
		when(mapParametroToParametroResponse.map(guardado))
				.thenReturn(ParametroResponse.builder().id(10L).nombre("Compostaje").build());

		ParametroResponse resultado = service.guardarParametro(dto);

		assertThat(resultado.getId()).isEqualTo(10L);
	}

	@Test
	void getAllParametrosDevuelveTodosMapeados() {
		PrincipioAgroecologico principio = principio(1L);
		when(repository.findAll()).thenReturn(Arrays.asList(parametro(1L, "A", true, principio)));
		when(mapParametroToParametroResponse.map(any(Parametro.class)))
				.thenReturn(ParametroResponse.builder().id(1L).nombre("A").build());

		List<ParametroResponse> resultado = service.getAllParametros();

		assertThat(resultado).hasSize(1);
	}

	@Test
	void getByNombreDevuelveElParametroSiExiste() throws ResourceNotFoundExc {
		PrincipioAgroecologico principio = principio(1L);
		when(repository.findByNombre("A")).thenReturn(Optional.of(parametro(1L, "A", true, principio)));

		ParametroResponse resultado = service.getByNombre("A");

		assertThat(resultado.getNombre()).isEqualTo("A");
	}

	@Test
	void getByNombreLanzaExcepcionSiNoExiste() {
		when(repository.findByNombre("A")).thenReturn(Optional.empty());

		assertThatThrownBy(() -> service.getByNombre("A")).isInstanceOf(ResourceNotFoundExc.class);
	}

	@Test
	void getByIdDevuelveElParametroSiExiste() {
		Parametro p = parametro(1L, "A", true, principio(1L));
		when(repository.findById(1L)).thenReturn(Optional.of(p));

		assertThat(service.getById(1L)).isEqualTo(p);
	}

	@Test
	void getByIdLanzaRuntimeExceptionSiNoExiste() {
		when(repository.findById(1L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> service.getById(1L)).isInstanceOf(RuntimeException.class);
	}

	@Test
	void updateStatusValidaElIdYLuegoInvierteElHabilitado() throws BadRequestExc, ResourceNotFoundExc {
		Parametro p = parametro(1L, "A", true, principio(1L));
		when(repository.findById(1L)).thenReturn(Optional.of(p));

		service.updateStatus(1L);

		verify(parametroValidation).validateID(1L);
		assertThat(p.getHabilitado()).isFalse();
	}

	@Test
	void updateStatusLanzaExcepcionSiNoExiste() {
		when(repository.findById(1L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> service.updateStatus(1L)).isInstanceOf(ResourceNotFoundExc.class);
	}

	@Test
	void updateLanzaExcepcionSiNombreEsBlank() throws BadRequestExc {
		ParametroDTO dto = ParametroDTO.builder().nombre(" ").principioAgroecologico(1).build();

		assertThatThrownBy(() -> service.update(1L, dto)).isInstanceOf(BadRequestExc.class);
		verify(parametroValidation).validateID(1L);
	}

	@Test
	void updateLanzaExcepcionSiParametroNoExiste() {
		ParametroDTO dto = ParametroDTO.builder().nombre("B").principioAgroecologico(1).build();
		when(repository.findById(1L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> service.update(1L, dto)).isInstanceOf(ResourceNotFoundExc.class);
	}

	@Test
	void updateLanzaExcepcionSiPrincipioNoExiste() {
		ParametroDTO dto = ParametroDTO.builder().nombre("B").principioAgroecologico(1).build();
		when(repository.findById(1L)).thenReturn(Optional.of(parametro(1L, "A", true, principio(1L))));
		when(principioAgroecologicoRepository.findById(1L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> service.update(1L, dto)).isInstanceOf(ResourceNotFoundExc.class);
	}

	@Test
	void updateLanzaExcepcionSiYaExisteOtroParametroConEseNombreParaElPrincipio() {
		ParametroDTO dto = ParametroDTO.builder().nombre("B").principioAgroecologico(1).build();
		PrincipioAgroecologico principio = principio(1L);
		when(repository.findById(1L)).thenReturn(Optional.of(parametro(1L, "A", true, principio)));
		when(principioAgroecologicoRepository.findById(1L)).thenReturn(Optional.of(principio));
		when(repository.findByNombreAndPrincipioAgroecologico("B", principio))
				.thenReturn(Optional.of(parametro(2L, "B", true, principio)));

		assertThatThrownBy(() -> service.update(1L, dto)).isInstanceOf(BadRequestExc.class);
	}

	@Test
	void updateActualizaSiEsValido() throws BadRequestExc, ResourceNotFoundExc {
		ParametroDTO dto = ParametroDTO.builder().nombre("B").situacionEsperable("Nueva").principioAgroecologico(1).build();
		PrincipioAgroecologico principio = principio(1L);
		Parametro existente = parametro(1L, "A", true, principio);
		when(repository.findById(1L)).thenReturn(Optional.of(existente));
		when(principioAgroecologicoRepository.findById(1L)).thenReturn(Optional.of(principio));
		when(repository.findByNombreAndPrincipioAgroecologico("B", principio)).thenReturn(Optional.empty());

		service.update(1L, dto);

		assertThat(existente.getNombre()).isEqualTo("B");
		assertThat(existente.getSituacionEsperable()).isEqualTo("Nueva");
		verify(repository).save(existente);
	}

	@Test
	void getParametrosHabilitadosFiltraLosDeshabilitados() {
		PrincipioAgroecologico principio = principio(1L);
		when(repository.findAll()).thenReturn(Arrays.asList(
				parametro(1L, "A", true, principio),
				parametro(2L, "B", false, principio)));
		when(mapParametroToParametroResponse.map(any(Parametro.class)))
				.thenAnswer(invocation -> {
					Parametro p = invocation.getArgument(0);
					return ParametroResponse.builder().id(p.getId()).nombre(p.getNombre()).build();
				});

		List<ParametroResponse> resultado = service.getParametrosHabilitados();

		assertThat(resultado).extracting("nombre").containsExactly("A");
	}

}
