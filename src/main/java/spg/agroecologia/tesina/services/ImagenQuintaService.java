package spg.agroecologia.tesina.services;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import spg.agroecologia.tesina.dtos.responses.ImagenResponse;
import spg.agroecologia.tesina.entities.ImagenQuinta;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;

public interface ImagenQuintaService {
	
	public ImagenQuinta getImagenById(Long imagenId) throws ResourceNotFoundExc;
	
	public void deleteImagenById(Long imagenId) throws BadRequestExc;

	public List<ImagenResponse> saveImagen(Integer quintaId, List<MultipartFile> files) throws BadRequestExc, ResourceNotFoundExc;
	
} 	 	
