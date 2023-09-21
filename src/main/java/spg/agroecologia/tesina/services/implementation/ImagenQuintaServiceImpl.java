package spg.agroecologia.tesina.services.implementation;

import java.util.Optional;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import spg.agroecologia.tesina.entities.ImagenQuinta;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.repositories.ImagenQuintaRepository;
import spg.agroecologia.tesina.services.ImagenQuintaService;

@Service
@RequiredArgsConstructor
public class ImagenQuintaServiceImpl implements ImagenQuintaService {
	
	private final ImagenQuintaRepository repository;
	
	@Override
	public ImagenQuinta getImagenById(Long imagenId) throws ResourceNotFoundExc {
		Optional<ImagenQuinta> optImagen = repository.findById(imagenId);
		if (!optImagen.isPresent()) {
			throw new ResourceNotFoundExc("No se encuentra la imagen buscada");
		}
		return optImagen.get();
	}
	

}
