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
import spg.agroecologia.tesina.entities.ImagenVisita;
import spg.agroecologia.tesina.entities.Quinta;
import spg.agroecologia.tesina.entities.Visita;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.repositories.ImagenVisitaRepository;
import spg.agroecologia.tesina.repositories.VisitaRepository;
import spg.agroecologia.tesina.services.ImagenVisitaService;

@RequiredArgsConstructor
@Service
public class ImagenVisitaServiceImpl implements ImagenVisitaService {
	
	private final ImagenVisitaRepository repository;
	private final VisitaRepository visitaRepository;
	
	@Override
	public ImagenVisita getImagenById(Long imagenId) throws ResourceNotFoundExc {
		Optional<ImagenVisita> optImagen = repository.findById(imagenId);
		if (!optImagen.isPresent()) {
			throw new ResourceNotFoundExc("No se encuentra la imagen buscada");
		}
		return optImagen.get();
	}

	@Override
	public void deleteImagenById(Long imagenId) throws BadRequestExc {
		if (imagenId == null) {
			throw new BadRequestExc("El parámetro 'ID' es obligatorio.");
		}
		this.repository.deleteById(imagenId);		
	}

	@Override
	public List<ImagenResponse> saveImagen(Integer visitaId, List<MultipartFile> files, String comentarioImagenes)
			throws BadRequestExc, ResourceNotFoundExc {
		if (visitaId == null) {
			throw new BadRequestExc("Visita id no puede ser nulo");
		}
		Optional<Visita> visita= this.visitaRepository.findById(visitaId.longValue());
		if (!visita.isPresent()) {
			throw new ResourceNotFoundExc("Visita con id: " + visitaId + " no se encuentra en la base de datos");
		}
		List<ImagenVisita> imagenes = new ArrayList<>();
		if (files != null) {
			files.stream().forEach(file -> {
				ImagenVisita imagen = new ImagenVisita();
				try {
					imagen.setNombre(file.getOriginalFilename());
					imagen.setType(file.getContentType());
					imagen.setVisita(visita.get());
					imagen.setSize(file.getSize());
					imagen.setContenido(file.getBytes());
				} catch (IOException e) {
					e.printStackTrace();
				}
				imagenes.add(imagen);
			});
		}
		visita.get().getImagenes().addAll(imagenes);
		visita.get().setComentarioImagenes(comentarioImagenes);
		List<ImagenVisita> imagenesGuardadas = this.repository.saveAll(imagenes);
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

}
