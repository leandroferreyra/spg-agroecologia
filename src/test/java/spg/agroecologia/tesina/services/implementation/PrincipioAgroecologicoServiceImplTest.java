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

import spg.agroecologia.tesina.dtos.requests.PrincipioAgroecologicoDTO;
import spg.agroecologia.tesina.dtos.responses.PrincipioAgroecologicoResponse;
import spg.agroecologia.tesina.entities.PrincipioAgroecologico;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.mappers.PrincipioAgroecologicoDTOToPrincipioAgroecologico;
import spg.agroecologia.tesina.repositories.PrincipioAgroecologicoRepository;

@ExtendWith(MockitoExtension.class)
class PrincipioAgroecologicoServiceImplTest {

	@Mock
	private PrincipioAgroecologicoRepository repository;

	@Mock
	private PrincipioAgroecologicoDTOToPrincipioAgroecologico mapper;

	@InjectMocks
	private PrincipioAgroecologicoServiceImpl service;

	private PrincipioAgroecologico principio(Long id, String nombre, boolean habilitado) {
		PrincipioAgroecologico p = new PrincipioAgroecologico();
		p.setId(id);
		p.setNombre(nombre);
		p.setHabilitado(habilitado);
		return p;
	}

	@Test
	void getPrincipiosAgroecologicosDevuelveTodos() {
		when(repository.findAll()).thenReturn(Arrays.asList(principio(1L, "Suelo", true), principio(2L, "Agua", false)));

		List<PrincipioAgroecologicoResponse> resultado = service.getPrincipiosAgroecologicos();

		assertThat(resultado).hasSize(2);
	}

	@Test
	void getPrincipiosAgroecologicosHabilitadosFiltraLosDeshabilitados() {
		when(repository.findAll()).thenReturn(Arrays.asList(principio(1L, "Suelo", true), principio(2L, "Agua", false)));

		List<PrincipioAgroecologicoResponse> resultado = service.getPrincipiosAgroecologicosHabilitados();

		assertThat(resultado).extracting("nombre").containsExactly("Suelo");
	}

	@Test
	void getPrincipioDevuelveElPrincipioSiExiste() throws ResourceNotFoundExc {
		when(repository.findById(1L)).thenReturn(Optional.of(principio(1L, "Suelo", true)));

		PrincipioAgroecologicoResponse resultado = service.getPrincipio(1);

		assertThat(resultado.getNombre()).isEqualTo("Suelo");
	}

	@Test
	void getPrincipioLanzaExcepcionSiNoExiste() {
		when(repository.findById(1L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> service.getPrincipio(1)).isInstanceOf(ResourceNotFoundExc.class);
	}

	@Test
	void updateStatusLanzaExcepcionSiIdEsNull() {
		assertThatThrownBy(() -> service.updateStatus(null)).isInstanceOf(BadRequestExc.class);
	}

	@Test
	void updateStatusLanzaExcepcionSiNoExiste() {
		when(repository.findById(1L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> service.updateStatus(1L)).isInstanceOf(ResourceNotFoundExc.class);
	}

	@Test
	void updateStatusInvierteElHabilitado() throws BadRequestExc, ResourceNotFoundExc {
		PrincipioAgroecologico p = principio(1L, "Suelo", true);
		when(repository.findById(1L)).thenReturn(Optional.of(p));

		service.updateStatus(1L);

		assertThat(p.getHabilitado()).isFalse();
		verify(repository).save(p);
	}

	@Test
	void updateNombreLanzaExcepcionSiIdEsNull() {
		PrincipioAgroecologicoDTO dto = PrincipioAgroecologicoDTO.builder().nombre("nuevo").build();

		assertThatThrownBy(() -> service.updateNombre(null, dto)).isInstanceOf(BadRequestExc.class);
	}

	@Test
	void updateNombreLanzaExcepcionSiNombreEsBlank() {
		PrincipioAgroecologicoDTO dto = PrincipioAgroecologicoDTO.builder().nombre(" ").build();

		assertThatThrownBy(() -> service.updateNombre(1L, dto)).isInstanceOf(BadRequestExc.class);
	}

	@Test
	void updateNombreLanzaExcepcionSiPrincipioNoExiste() {
		PrincipioAgroecologicoDTO dto = PrincipioAgroecologicoDTO.builder().nombre("nuevo").build();
		when(repository.findById(1L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> service.updateNombre(1L, dto)).isInstanceOf(ResourceNotFoundExc.class);
	}

	@Test
	void updateNombreLanzaExcepcionSiYaExisteOtroConEseNombre() {
		PrincipioAgroecologicoDTO dto = PrincipioAgroecologicoDTO.builder().nombre("nuevo").build();
		when(repository.findById(1L)).thenReturn(Optional.of(principio(1L, "viejo", true)));
		when(repository.findByNombre("nuevo")).thenReturn(Optional.of(principio(2L, "nuevo", true)));

		assertThatThrownBy(() -> service.updateNombre(1L, dto)).isInstanceOf(BadRequestExc.class);
		verify(repository, never()).save(any());
	}

	@Test
	void updateNombreActualizaSiEsValido() throws BadRequestExc, ResourceNotFoundExc {
		PrincipioAgroecologicoDTO dto = PrincipioAgroecologicoDTO.builder().nombre("nuevo").build();
		PrincipioAgroecologico existente = principio(1L, "viejo", true);
		when(repository.findById(1L)).thenReturn(Optional.of(existente));
		when(repository.findByNombre("nuevo")).thenReturn(Optional.empty());

		service.updateNombre(1L, dto);

		assertThat(existente.getNombre()).isEqualTo("nuevo");
	}

	@Test
	void saveLanzaExcepcionSiNombreEsBlank() {
		PrincipioAgroecologicoDTO dto = PrincipioAgroecologicoDTO.builder().nombre(" ").build();

		assertThatThrownBy(() -> service.save(dto)).isInstanceOf(BadRequestExc.class);
	}

	@Test
	void saveLanzaExcepcionSiYaExisteUnoConEseNombre() {
		PrincipioAgroecologicoDTO dto = PrincipioAgroecologicoDTO.builder().nombre("Suelo").build();
		when(repository.findByNombre("Suelo")).thenReturn(Optional.of(principio(1L, "Suelo", true)));

		assertThatThrownBy(() -> service.save(dto)).isInstanceOf(BadRequestExc.class);
	}

	@Test
	void saveGuardaElPrincipioSiEsValido() throws BadRequestExc {
		PrincipioAgroecologicoDTO dto = PrincipioAgroecologicoDTO.builder().nombre("Suelo").build();
		when(repository.findByNombre("Suelo")).thenReturn(Optional.empty());
		when(mapper.map(dto)).thenReturn(principio(null, "Suelo", true));
		when(repository.save(any(PrincipioAgroecologico.class))).thenReturn(principio(1L, "Suelo", true));

		PrincipioAgroecologicoResponse resultado = service.save(dto);

		assertThat(resultado.getId()).isEqualTo(1L);
	}

}
