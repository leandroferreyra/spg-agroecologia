package spg.agroecologia.tesina.servicesImpl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.controllers.HomeController;
import spg.agroecologia.tesina.dtos.requests.HomeDTO;
import spg.agroecologia.tesina.dtos.responses.HomeResponse;
import spg.agroecologia.tesina.entities.Home;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.mappers.HomeConverter;
import spg.agroecologia.tesina.repositories.HomeRepository;
import spg.agroecologia.tesina.services.HomeService;

@Slf4j
@Service
@Transactional
public class HomeServiceImpl implements HomeService {
	
	@Autowired
	private HomeRepository homeRepository;

	@Autowired
	private HomeConverter homeConverter;
	
	@Transactional(readOnly=true)	
	@Override
	public List<HomeResponse> getHome() {
		List<Home> list = (List<Home>) this.homeRepository.findAll();
		return (list.stream().map(this.homeConverter::convert).collect(Collectors.toList()));
	}

	@Transactional	
	@Override
	public HomeResponse saveHome(HomeDTO home) throws BadRequestExc {
		if (home.getTitulo().isEmpty() || home.getContenido().isEmpty()) {
			throw new BadRequestExc("Campo título y contenido son requeridos.");
		}
		Home homeGuardada = this.homeRepository.save(this.homeConverter.convertFromDTO(home));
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
