package spg.agroecologia.tesina.servicesImpl;

import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import spg.agroecologia.tesina.entities.ImagenQuinta;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.repositories.ImagenQuintaRepository;
import spg.agroecologia.tesina.services.ImagenQuintaService;

@Service
public class ImagenQuintaServiceImpl implements ImagenQuintaService {
	
	@Autowired
	private ImagenQuintaRepository repository;
	
	@Override
	public ImagenQuinta getImagenById(Long imagenId) throws ResourceNotFoundExc {
		Optional<ImagenQuinta> optImagen = repository.findById(imagenId);
		if (!optImagen.isPresent()) {
			throw new ResourceNotFoundExc("No se encuentra la imagen buscada");
		}
		return optImagen.get();
	}
	

}
