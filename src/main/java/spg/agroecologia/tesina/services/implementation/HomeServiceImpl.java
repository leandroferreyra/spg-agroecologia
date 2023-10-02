package spg.agroecologia.tesina.services.implementation;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.dtos.requests.HomeDTO;
import spg.agroecologia.tesina.dtos.responses.HomeResponse;
import spg.agroecologia.tesina.entities.Home;
import spg.agroecologia.tesina.entities.ImagenHome;
import spg.agroecologia.tesina.entities.ImagenQuinta;
import spg.agroecologia.tesina.entities.Quinta;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.mappers.HomeConverter;
import spg.agroecologia.tesina.repositories.HomeRepository;
import spg.agroecologia.tesina.services.HomeService;

@RequiredArgsConstructor
@Slf4j
@Service
public class HomeServiceImpl implements HomeService {
	
	private final HomeRepository homeRepository;
	private final HomeConverter homeConverter;
	
	@Transactional(readOnly=true)	
	@Override
	public List<HomeResponse> getHome() {
		List<Home> list = (List<Home>) this.homeRepository.findAll();
		return (list.stream().map(this.homeConverter::convert).collect(Collectors.toList()));
	}

	@Transactional
	@Override
	public HomeResponse saveHome(HomeDTO home, List<MultipartFile> files) throws BadRequestExc {
		if (home.getTitulo().isEmpty() || home.getContenido().isEmpty()) {
			throw new BadRequestExc("Campo título y contenido son requeridos.");
		}
		
		Home homeEntity = new Home();
		homeEntity.setTitulo(home.getTitulo());
		homeEntity.setContenido(home.getContenido());
	
		List<ImagenHome> imagenes = new ArrayList<>();
		if (files != null) {
			files.stream().forEach(file -> {
				ImagenHome imagen = new ImagenHome();
				try {
					imagen.setNombre(file.getName());
					imagen.setType(file.getContentType());
					imagen.setHome(homeEntity);
					imagen.setSize(file.getSize());
					imagen.setContenido(file.getBytes());
				} catch (IOException e) {
					e.printStackTrace();
				}
				imagenes.add(imagen);
			});
		}
		homeEntity.setImagenes(imagenes);
		Home homeGuardada = this.homeRepository.save(homeEntity);
		return this.homeConverter.convert(homeGuardada);
	}

	@Override
	public HomeResponse getHomeByID(Long id) throws ResourceNotFoundExc, BadRequestExc {
		if (id == null) {
			log.error("El parámetro 'ID' es obligatorio.");
			throw new BadRequestExc("El parámetro 'ID' es obligatorio.");
		}
		Optional<Home> home = this.homeRepository.findById(id);
		if (!home.isPresent()) {
			throw new ResourceNotFoundExc("No existe contenido con id " + id);
		}
		return HomeResponse.builder()
				.id(home.get().getId())
				.titulo(home.get().getTitulo())
				.contenido(home.get().getContenido())
				.build();
	}

	@Transactional
	@Override
	public void deleteByID(Long id) {
		this.homeRepository.deleteById(id);
	}


}
