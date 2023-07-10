package spg.agroecologia.tesina.servicesImpl;

import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import spg.agroecologia.tesina.entities.ImagenVisita;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.repositories.ImagenVisitaRepository;
import spg.agroecologia.tesina.services.ImagenVisitaService;

@Service
public class ImagenVisitaServiceImpl implements ImagenVisitaService {
	
	@Autowired
	private ImagenVisitaRepository repository;
	
	@Override
	public ImagenVisita getImagenById(Long imagenId) throws ResourceNotFoundExc {
		Optional<ImagenVisita> optImagen = repository.findById(imagenId);
		if (!optImagen.isPresent()) {
			throw new ResourceNotFoundExc("No se encuentra la imagen buscada");
		}
		return optImagen.get();
	}
	

}
