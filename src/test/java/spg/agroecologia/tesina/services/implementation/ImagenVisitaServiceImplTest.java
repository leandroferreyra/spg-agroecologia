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
import spg.agroecologia.tesina.entities.ImagenVisita;
import spg.agroecologia.tesina.entities.Visita;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.repositories.ImagenVisitaRepository;
import spg.agroecologia.tesina.repositories.VisitaRepository;

@ExtendWith(MockitoExtension.class)
class ImagenVisitaServiceImplTest {

	@Mock
	private ImagenVisitaRepository repository;

	@Mock
	private VisitaRepository visitaRepository;

	@InjectMocks
	private ImagenVisitaServiceImpl service;

	@Test
	void getImagenByIdDevuelveLaImagenSiExiste() throws ResourceNotFoundExc {
		ImagenVisita imagen = new ImagenVisita();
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
	void saveImagenLanzaExcepcionSiVisitaIdEsNull() {
		assertThatThrownBy(() -> service.saveImagen(null, new ArrayList<>())).isInstanceOf(BadRequestExc.class);
	}

	@Test
	void saveImagenLanzaExcepcionSiVisitaNoExiste() {
		when(visitaRepository.findById(1L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> service.saveImagen(1, new ArrayList<>())).isInstanceOf(ResourceNotFoundExc.class);
	}

	@Test
	void saveImagenGuardaLosArchivosYLosAsociaALaVisita() throws BadRequestExc, ResourceNotFoundExc {
		Visita visita = new Visita();
		visita.setId(1L);
		visita.setImagenes(new ArrayList<>());
		when(visitaRepository.findById(1L)).thenReturn(Optional.of(visita));

		MultipartFile file = new MockMultipartFile("foto", "foto.png", "image/png", "contenido".getBytes());
		List<MultipartFile> files = Arrays.asList(file);

		ImagenVisita guardada = new ImagenVisita();
		guardada.setId(10L);
		guardada.setType("image/png");
		guardada.setContenido("contenido".getBytes());
		when(repository.saveAll(anyList())).thenReturn(Arrays.asList(guardada));

		List<ImagenResponse> resultado = service.saveImagen(1, files);

		assertThat(resultado).hasSize(1);
		assertThat(resultado.get(0).getId()).isEqualTo(10L);
		assertThat(visita.getImagenes()).hasSize(1);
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
