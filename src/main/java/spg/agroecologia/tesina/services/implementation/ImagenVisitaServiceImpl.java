package spg.agroecologia.tesina.services.implementation;

import java.util.Optional;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import spg.agroecologia.tesina.entities.ImagenVisita;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.repositories.ImagenVisitaRepository;
import spg.agroecologia.tesina.services.ImagenVisitaService;

@RequiredArgsConstructor
@Service
public class ImagenVisitaServiceImpl implements ImagenVisitaService {
	
	private final ImagenVisitaRepository repository;
	
	@Override
	public ImagenVisita getImagenById(Long imagenId) throws ResourceNotFoundExc {
		Optional<ImagenVisita> optImagen = repository.findById(imagenId);
		if (!optImagen.isPresent()) {
			throw new ResourceNotFoundExc("No se encuentra la imagen buscada");
		}
		return optImagen.get();
	}
	

}
