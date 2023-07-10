package spg.agroecologia.tesina.services;

import spg.agroecologia.tesina.entities.ImagenQuinta;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;

public interface ImagenQuintaService {
	
	public ImagenQuinta getImagenById(Long imagenId) throws ResourceNotFoundExc;
	
}
