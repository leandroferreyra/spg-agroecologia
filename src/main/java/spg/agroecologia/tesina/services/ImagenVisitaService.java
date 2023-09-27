package spg.agroecologia.tesina.services;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import spg.agroecologia.tesina.dtos.responses.ImagenResponse;
import spg.agroecologia.tesina.entities.ImagenVisita;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;

public interface ImagenVisitaService {
	
	public ImagenVisita getImagenById(Long imagenId) throws ResourceNotFoundExc;
	
	public void deleteImagenById(Long imagenId) throws BadRequestExc;

	public List<ImagenResponse> saveImagen(Integer visitaId, List<MultipartFile> files, String comentarioImagenes) throws BadRequestExc, ResourceNotFoundExc;

}
