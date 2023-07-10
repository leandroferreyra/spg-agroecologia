package spg.agroecologia.tesina.services;

import spg.agroecologia.tesina.entities.ImagenVisita;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;

public interface ImagenVisitaService {
	
	public ImagenVisita getImagenById(Long imagenId) throws ResourceNotFoundExc;
	
}
