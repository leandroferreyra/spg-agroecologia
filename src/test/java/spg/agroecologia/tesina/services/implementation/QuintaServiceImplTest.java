package spg.agroecologia.tesina.services.implementation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import spg.agroecologia.tesina.dtos.requests.QuintaDTO;
import spg.agroecologia.tesina.dtos.responses.QuintaResponse;
import spg.agroecologia.tesina.entities.Quinta;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.mappers.QuintaDTOToQuinta;
import spg.agroecologia.tesina.mappers.QuintaResponseToQuinta;
import spg.agroecologia.tesina.mappers.QuintaToQuintaResponse;
import spg.agroecologia.tesina.repositories.QuintaRepository;

@ExtendWith(MockitoExtension.class)
class QuintaServiceImplTest {

	@Mock
	private QuintaRepository quintaRepository;

	@Mock
	private QuintaDTOToQuinta quintaMapper;

	@Mock
	private QuintaResponseToQuinta responseToEntity;

	@Mock
	private QuintaToQuintaResponse mapQuintaToResponse;

	@InjectMocks
	private QuintaServiceImpl service;

	private Quinta quinta(Long id) {
		Quinta q = new Quinta();
		q.setId(id);
		q.setImagenes(new ArrayList<>());
		return q;
	}

	@Test
	void getAllQuintasDevuelveTodasMapeadas() {
		when(quintaRepository.findAll()).thenReturn(Arrays.asList(quinta(1L)));
		when(mapQuintaToResponse.map(any(Quinta.class))).thenReturn(QuintaResponse.builder().id(1L).build());

		List<QuintaResponse> resultado = service.getAllQuintas();

		assertThat(resultado).hasSize(1);
	}

	@Test
	void getQuintaDevuelveLaQuintaSiExiste() throws ResourceNotFoundExc {
		when(quintaRepository.findById(1L)).thenReturn(Optional.of(quinta(1L)));
		when(mapQuintaToResponse.map(any(Quinta.class))).thenReturn(QuintaResponse.builder().id(1L).build());

		QuintaResponse resultado = service.getQuinta(1L);

		assertThat(resultado.getId()).isEqualTo(1L);
	}

	@Test
	void getQuintaLanzaExcepcionSiNoExiste() {
		when(quintaRepository.findById(1L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> service.getQuinta(1L)).isInstanceOf(ResourceNotFoundExc.class);
	}

	@Test
	void saveQuintaSinArchivosGuardaLaQuintaConListaDeImagenesVacia() throws Exception {
		QuintaDTO dto = new QuintaDTO();
		Quinta mapeada = new Quinta();
		when(quintaMapper.map(dto)).thenReturn(mapeada);
		when(quintaRepository.save(mapeada)).thenReturn(quinta(1L));
		when(mapQuintaToResponse.map(any(Quinta.class))).thenReturn(QuintaResponse.builder().id(1L).build());

		QuintaResponse resultado = service.saveQuinta(dto, null);

		assertThat(resultado.getId()).isEqualTo(1L);
		assertThat(mapeada.getImagenes()).isEmpty();
	}

	@Test
	void saveQuintaConArchivosLosAsociaComoImagenes() throws Exception {
		QuintaDTO dto = new QuintaDTO();
		Quinta mapeada = new Quinta();
		when(quintaMapper.map(dto)).thenReturn(mapeada);
		when(quintaRepository.save(mapeada)).thenReturn(quinta(1L));
		when(mapQuintaToResponse.map(any(Quinta.class))).thenReturn(QuintaResponse.builder().id(1L).build());

		MultipartFile file = new MockMultipartFile("foto", "foto.png", "image/png", "contenido".getBytes());

		service.saveQuinta(dto, Arrays.asList(file));

		assertThat(mapeada.getImagenes()).hasSize(1);
		assertThat(mapeada.getImagenes().get(0).getType()).isEqualTo("image/png");
	}

	@Test
	void deleteQuintaByIDLanzaExcepcionSiNoExiste() {
		when(quintaRepository.findById(1L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> service.deleteQuintaByID(1L)).isInstanceOf(ResourceNotFoundExc.class);
	}

	@Test
	void deleteQuintaByIDEliminaSiExiste() throws ResourceNotFoundExc {
		when(quintaRepository.findById(1L)).thenReturn(Optional.of(quinta(1L)));

		service.deleteQuintaByID(1L);

		verify(quintaRepository).deleteById(1L);
	}

	@Test
	void existsQuintaByIDDelegaEnElRepositorio() {
		when(quintaRepository.existsById(1L)).thenReturn(true);

		assertThat(service.existsQuintaByID(1L)).isTrue();
	}

	@Test
	void updateQuintaActualizaLosCamposYGuarda() throws ResourceNotFoundExc {
		QuintaResponse response = QuintaResponse.builder().id(1L).build();
		QuintaDTO dto = new QuintaDTO();
		dto.setOrganizacion("Nueva org");
		dto.setNombreProductor("Nuevo productor");
		dto.setDireccion("Nueva dir");
		dto.setSuperficieTotalCampo(10D);
		dto.setSuperficieTotalInvernaculo(5D);
		dto.setSuperficieAgroecologiaCampo(2D);
		dto.setSuperficieAgroecologiaInvernaculo(1D);
		dto.setSelloGarantia("Sello");

		Quinta mapeada = quinta(1L);
		when(responseToEntity.map(response)).thenReturn(mapeada);
		when(quintaRepository.save(mapeada)).thenReturn(mapeada);
		when(mapQuintaToResponse.map(mapeada)).thenReturn(QuintaResponse.builder().id(1L).organizacion("Nueva org").build());

		QuintaResponse resultado = service.updateQuinta(response, dto, null);

		assertThat(resultado.getOrganizacion()).isEqualTo("Nueva org");
		assertThat(response.getOrganizacion()).isEqualTo("Nueva org");
		assertThat(mapeada.getFechaActualizacion()).isEqualTo(LocalDate.now());
	}

	@Test
	void modificarFechaUltimaVisitaDelegaEnElRepositorio() {
		LocalDate fecha = LocalDate.now();

		service.modificarFechaUltimaVisita(1L, fecha);

		verify(quintaRepository).modificarFechaUltimaVisita(1L, LocalDate.now(), fecha);
	}

}
