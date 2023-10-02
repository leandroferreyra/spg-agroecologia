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
import spg.agroecologia.tesina.entities.Home;
import spg.agroecologia.tesina.entities.ImagenHome;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.repositories.HomeRepository;
import spg.agroecologia.tesina.repositories.ImagenHomeRepository;
import spg.agroecologia.tesina.services.ImagenHomeService;

@Service
@RequiredArgsConstructor
public class ImagenHomeServiceImpl implements ImagenHomeService {
	
	private final ImagenHomeRepository repository;
	private final HomeRepository homeRepository;
	
	@Override
	public ImagenHome getImagenById(Long imagenId) throws ResourceNotFoundExc {
		Optional<ImagenHome> optImagen = repository.findById(imagenId);
		if (!optImagen.isPresent()) {
			throw new ResourceNotFoundExc("No se encuentra la imagen buscada");
		}
		return optImagen.get();
	}
	
	@Override
	public List<ImagenResponse> saveImagen(Integer homeId, List<MultipartFile> files) throws BadRequestExc, ResourceNotFoundExc {
		if (homeId == null) {
			throw new BadRequestExc("Home id no puede ser nulo");
		}
		Optional<Home> home= this.homeRepository.findById(homeId.longValue());
		if (!home.isPresent()) {
			throw new ResourceNotFoundExc("Home con id: " + homeId + " no se encuentra en la base de datos");
		}
		List<ImagenHome> imagenes = new ArrayList<>();
		if (files != null) {
			files.stream().forEach(file -> {
				ImagenHome imagen = new ImagenHome();
				try {
					imagen.setNombre(file.getOriginalFilename());
					imagen.setType(file.getContentType());
					imagen.setHome(home.get());
					imagen.setSize(file.getSize());
					imagen.setContenido(file.getBytes());
				} catch (IOException e) {
					e.printStackTrace();
				}
				imagenes.add(imagen);
			});
		}
		home.get().getImagenes().addAll(imagenes);
		List<ImagenHome> imagenesGuardadas = this.repository.saveAll(imagenes);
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
