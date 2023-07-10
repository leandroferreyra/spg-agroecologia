package spg.agroecologia.tesina.servicesImpl;

import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import spg.agroecologia.tesina.entities.ImagenQuinta;
import spg.agroecologia.tesina.repositories.ImagenQuintaRepository;
import spg.agroecologia.tesina.services.ImagenQuintaService;

@Service
public class ImagenQuintaServiceImpl implements ImagenQuintaService {
	
//	@Autowired
//	private ImagenQuintaRepository imageRepository;
//
//	@Transactional
//	@Override
//	public void guardarImagen(ImagenQuinta img) {
//		this.imageRepository.save(img);
//	}
//
//	@Transactional(readOnly = true)
//	@Override
//	public Optional<ImagenQuinta> findByQuinta(Long idQuinta) {
//		return this.imageRepository.findByIdQuinta(idQuinta);
//	}
//
//	@Transactional
//	@Override
//	public void deleteImageByQuinta(Long idQuinta) {
//		this.imageRepository.deleteByIdQuinta(idQuinta);
//	}

}
