package spg.agroecologia.tesina.services.implementation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import spg.agroecologia.tesina.dtos.requests.PosicionDTO;
import spg.agroecologia.tesina.dtos.responses.PosicionResponse;
import spg.agroecologia.tesina.entities.Posicion;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.mappers.PosicionDTOToPosicion;
import spg.agroecologia.tesina.repositories.PosicionRepository;

@ExtendWith(MockitoExtension.class)
class PosicionServiceImplTest {

	@Mock
	private PosicionRepository posicionRepository;

	@Mock
	private PosicionDTOToPosicion mapper;

	@InjectMocks
	private PosicionServiceImpl service;

	private Posicion posicion(Long id, String nombre, boolean habilitado) {
		Posicion p = new Posicion();
		p.setId(id);
		p.setNombre(nombre);
		p.setHabilitado(habilitado);
		return p;
	}

	@Test
	void getPosicionesDevuelveTodasMapeadas() {
		when(posicionRepository.findAll()).thenReturn(Arrays.asList(posicion(1L, "Productor/a", true)));

		java.util.List<PosicionResponse> resultado = service.getPosiciones();

		assertThat(resultado).hasSize(1);
		assertThat(resultado.get(0).getNombre()).isEqualTo("Productor/a");
	}

	@Test
	void getPosicionDevuelveLaPosicionSiExiste() throws ResourceNotFoundExc {
		when(posicionRepository.findById(1L)).thenReturn(Optional.of(posicion(1L, "Productor/a", true)));

		PosicionResponse resultado = service.getPosicion(1);

		assertThat(resultado.getId()).isEqualTo(1L);
		assertThat(resultado.getNombre()).isEqualTo("Productor/a");
	}

	@Test
	void getPosicionLanzaExcepcionSiNoExiste() {
		when(posicionRepository.findById(1L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> service.getPosicion(1)).isInstanceOf(ResourceNotFoundExc.class);
	}

	@Test
	void saveLanzaExcepcionSiNombreEsBlank() {
		PosicionDTO dto = PosicionDTO.builder().nombre(" ").build();

		assertThatThrownBy(() -> service.save(dto)).isInstanceOf(BadRequestExc.class);
	}

	@Test
	void saveLanzaExcepcionSiYaExisteUnaPosicionConEseNombre() {
		PosicionDTO dto = PosicionDTO.builder().nombre("Productor/a").build();
		when(posicionRepository.findByNombre("Productor/a")).thenReturn(Optional.of(posicion(1L, "Productor/a", true)));

		assertThatThrownBy(() -> service.save(dto)).isInstanceOf(BadRequestExc.class);
	}

	@Test
	void saveGuardaLaPosicionSiEsValida() throws BadRequestExc {
		PosicionDTO dto = PosicionDTO.builder().nombre("Productor/a").build();
		when(posicionRepository.findByNombre("Productor/a")).thenReturn(Optional.empty());
		when(mapper.map(dto)).thenReturn(posicion(null, "Productor/a", true));
		when(posicionRepository.save(any(Posicion.class))).thenReturn(posicion(1L, "Productor/a", true));

		PosicionResponse resultado = service.save(dto);

		assertThat(resultado.getId()).isEqualTo(1L);
	}

	@Test
	void updateStatusLanzaExcepcionSiIdEsNull() {
		assertThatThrownBy(() -> service.updateStatus(null)).isInstanceOf(BadRequestExc.class);
	}

	@Test
	void updateStatusLanzaExcepcionSiNoExiste() {
		when(posicionRepository.findById(1L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> service.updateStatus(1L)).isInstanceOf(ResourceNotFoundExc.class);
	}

	@Test
	void updateStatusInvierteElHabilitado() throws BadRequestExc, ResourceNotFoundExc {
		Posicion p = posicion(1L, "Productor/a", true);
		when(posicionRepository.findById(1L)).thenReturn(Optional.of(p));

		service.updateStatus(1L);

		assertThat(p.getHabilitado()).isFalse();
		verify(posicionRepository, times(1)).save(p);
	}

	@Test
	void updateNombreLanzaExcepcionSiIdEsNull() {
		PosicionDTO dto = PosicionDTO.builder().nombre("nuevo").build();

		assertThatThrownBy(() -> service.updateNombre(null, dto)).isInstanceOf(BadRequestExc.class);
	}

	@Test
	void updateNombreLanzaExcepcionSiNombreEsBlank() {
		PosicionDTO dto = PosicionDTO.builder().nombre(" ").build();

		assertThatThrownBy(() -> service.updateNombre(1L, dto)).isInstanceOf(BadRequestExc.class);
	}

	@Test
	void updateNombreLanzaExcepcionSiPosicionNoExiste() {
		PosicionDTO dto = PosicionDTO.builder().nombre("nuevo").build();
		when(posicionRepository.findById(1L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> service.updateNombre(1L, dto)).isInstanceOf(ResourceNotFoundExc.class);
	}

	@Test
	void updateNombreLanzaExcepcionSiYaExisteOtraConEseNombre() {
		PosicionDTO dto = PosicionDTO.builder().nombre("nuevo").build();
		when(posicionRepository.findById(1L)).thenReturn(Optional.of(posicion(1L, "viejo", true)));
		when(posicionRepository.findByNombre("nuevo")).thenReturn(Optional.of(posicion(2L, "nuevo", true)));

		assertThatThrownBy(() -> service.updateNombre(1L, dto)).isInstanceOf(BadRequestExc.class);
		verify(posicionRepository, never()).save(any());
	}

	@Test
	void updateNombreActualizaSiEsValido() throws BadRequestExc, ResourceNotFoundExc {
		PosicionDTO dto = PosicionDTO.builder().nombre("nuevo").build();
		Posicion existente = posicion(1L, "viejo", true);
		when(posicionRepository.findById(1L)).thenReturn(Optional.of(existente));
		when(posicionRepository.findByNombre("nuevo")).thenReturn(Optional.empty());

		service.updateNombre(1L, dto);

		assertThat(existente.getNombre()).isEqualTo("nuevo");
		verify(posicionRepository).save(existente);
	}

}
