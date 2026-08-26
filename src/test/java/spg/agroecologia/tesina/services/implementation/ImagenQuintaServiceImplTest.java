package spg.agroecologia.tesina.services.implementation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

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

import spg.agroecologia.tesina.dtos.responses.ImagenResponse;
import spg.agroecologia.tesina.entities.ImagenQuinta;
import spg.agroecologia.tesina.entities.Quinta;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.repositories.ImagenQuintaRepository;
import spg.agroecologia.tesina.repositories.QuintaRepository;

@ExtendWith(MockitoExtension.class)
class ImagenQuintaServiceImplTest {

	@Mock
	private ImagenQuintaRepository repository;

	@Mock
	private QuintaRepository quintaRepository;

	@InjectMocks
	private ImagenQuintaServiceImpl service;

	@Test
	void getImagenByIdDevuelveLaImagenSiExiste() throws ResourceNotFoundExc {
		ImagenQuinta imagen = new ImagenQuinta();
		imagen.setId(1L);
		when(repository.findById(1L)).thenReturn(Optional.of(imagen));

		assertThat(service.getImagenById(1L)).isEqualTo(imagen);
	}

	@Test
	void getImagenByIdLanzaExcepcionSiNoExiste() {
		when(repository.findById(1L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> service.getImagenById(1L)).isInstanceOf(ResourceNotFoundExc.class);
	}

	@Test
	void saveImagenLanzaExcepcionSiQuintaIdEsNull() {
		assertThatThrownBy(() -> service.saveImagen(null, new ArrayList<>())).isInstanceOf(BadRequestExc.class);
	}

	@Test
	void saveImagenLanzaExcepcionSiQuintaNoExiste() {
		when(quintaRepository.findById(1L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> service.saveImagen(1, new ArrayList<>())).isInstanceOf(ResourceNotFoundExc.class);
	}

	@Test
	void saveImagenGuardaLosArchivosYLosAsociaALaQuinta() throws BadRequestExc, ResourceNotFoundExc {
		Quinta quinta = new Quinta();
		quinta.setId(1L);
		quinta.setImagenes(new ArrayList<>());
		when(quintaRepository.findById(1L)).thenReturn(Optional.of(quinta));

		MultipartFile file = new MockMultipartFile("foto", "foto.png", "image/png", "contenido".getBytes());
		List<MultipartFile> files = Arrays.asList(file);

		ImagenQuinta guardada = new ImagenQuinta();
		guardada.setId(10L);
		guardada.setType("image/png");
		guardada.setContenido("contenido".getBytes());
		when(repository.saveAll(anyList())).thenReturn(Arrays.asList(guardada));

		List<ImagenResponse> resultado = service.saveImagen(1, files);

		assertThat(resultado).hasSize(1);
		assertThat(resultado.get(0).getId()).isEqualTo(10L);
		assertThat(quinta.getImagenes()).hasSize(1);
	}

	@Test
	void deleteImagenByIdLanzaExcepcionSiIdEsNull() {
		assertThatThrownBy(() -> service.deleteImagenById(null)).isInstanceOf(BadRequestExc.class);
	}

	@Test
	void deleteImagenByIdDelegaEnElRepositorio() throws BadRequestExc {
		service.deleteImagenById(1L);

		verify(repository).deleteById(1L);
	}

}
