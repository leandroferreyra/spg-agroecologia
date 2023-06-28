package spg.agroecologia.tesina.services;

import java.util.Optional;

import spg.agroecologia.tesina.entities.ImageModel;

public interface ImageService {
	
	void guardarImagen(ImageModel img);
	
	Optional<ImageModel> findByQuinta(Long idQuinta);
	
	void deleteImageByQuinta(Long idQuinta);

}
