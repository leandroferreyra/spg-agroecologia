package spg.agroecologia.tesina.services.implementation;

import java.io.IOException;
import java.sql.Blob;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.sql.rowset.serial.SerialBlob;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import lombok.RequiredArgsConstructor;
import spg.agroecologia.tesina.dtos.responses.ImagenResponse;
import spg.agroecologia.tesina.entities.ImagenQuinta;
import spg.agroecologia.tesina.entities.Quinta;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.repositories.ImagenQuintaRepository;
import spg.agroecologia.tesina.repositories.QuintaRepository;
import spg.agroecologia.tesina.services.ImagenQuintaService;

@Service
@RequiredArgsConstructor
public class ImagenQuintaServiceImpl implements ImagenQuintaService {
	
	private final ImagenQuintaRepository repository;
	private final QuintaRepository quintaRepository;
	
	@Override
	public ImagenQuinta getImagenById(Long imagenId) throws ResourceNotFoundExc {
		Optional<ImagenQuinta> optImagen = repository.findById(imagenId);
		if (!optImagen.isPresent()) {
			throw new ResourceNotFoundExc("No se encuentra la imagen buscada");
		}
		return optImagen.get();
	}
	
	@Override
	public List<ImagenResponse> saveImagen(Integer quintaId, List<MultipartFile> files) throws BadRequestExc, ResourceNotFoundExc {
		if (quintaId == null) {
			throw new BadRequestExc("Quinta id no puede ser nulo");
		}
		Optional<Quinta> quinta = this.quintaRepository.findById(quintaId.longValue());
		if (!quinta.isPresent()) {
			throw new ResourceNotFoundExc("Quinta con id: " + quintaId + " no se encuentra en la base de datos");
		}
		List<ImagenQuinta> imagenes = new ArrayList<>();
		if (files != null) {
			files.stream().forEach(file -> {
				ImagenQuinta imagen = new ImagenQuinta();
				try {
					imagen.setNombre(file.getOriginalFilename());
					imagen.setType(file.getContentType());
					imagen.setQuinta(quinta.get());
					imagen.setSize(file.getSize());
					imagen.setContenido(file.getBytes());
				} catch (IOException e) {
					e.printStackTrace();
				}
				imagenes.add(imagen);
			});
		}
		quinta.get().getImagenes().addAll(imagenes);
		List<ImagenQuinta> imagenesGuardadas = this.repository.saveAll(imagenes);
		return imagenesGuardadas.stream().map(imagen -> 
				{
					try {
						return ImagenResponse.builder().id(imagen.getId()).tipo(imagen.getType()).contenido(convertirBytesABlob(imagen.getContenido())).build();
					} catch (SQLException e) {
						e.printStackTrace();
					}
					return null;
				}).collect(Collectors.toList());
	}
		
	private Blob convertirBytesABlob(byte[] bytes) throws SQLException {
	    return new SerialBlob(bytes);
	}


	@Override
	public void deleteImagenById(Long imagenId) throws BadRequestExc {
		if (imagenId == null) {
			throw new BadRequestExc("El parámetro 'ID' es obligatorio.");
		}
		this.repository.deleteById(imagenId);
	}


	

}
