package spg.agroecologia.tesina.servicesImpl;

import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import spg.agroecologia.tesina.entities.ImageModel;
import spg.agroecologia.tesina.repositories.ImageRepository;
import spg.agroecologia.tesina.services.ImageService;

@Service
public class ImageServiceImpl implements ImageService {
	
	@Autowired
	private ImageRepository imageRepository;

	@Transactional
	@Override
	public void guardarImagen(ImageModel img) {
		this.imageRepository.save(img);
	}

	@Transactional(readOnly = true)
	@Override
	public Optional<ImageModel> findByQuinta(Long idQuinta) {
		return this.imageRepository.findByIdQuinta(idQuinta);
	}

	@Transactional
	@Override
	public void deleteImageByQuinta(Long idQuinta) {
		this.imageRepository.deleteByIdQuinta(idQuinta);
	}

}
