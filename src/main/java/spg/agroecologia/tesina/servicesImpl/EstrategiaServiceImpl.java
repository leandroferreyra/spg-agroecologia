package spg.agroecologia.tesina.servicesImpl;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.dtos.requests.EstrategiaDTO;
import spg.agroecologia.tesina.entities.Estrategia;
import spg.agroecologia.tesina.mappers.EstrategiaDTOToEstrategia;
import spg.agroecologia.tesina.repositories.EstrategiaRepository;
import spg.agroecologia.tesina.services.EstrategiaService;

@Slf4j
@Service
@Transactional
public class EstrategiaServiceImpl implements EstrategiaService {

	@Autowired
	private EstrategiaRepository repository;
	
	@Autowired
	private EstrategiaDTOToEstrategia mapper;
	
	@Transactional(readOnly=true)	
	@Override
	public List<Estrategia> getAllEstrategias() {
		return (List<Estrategia>) this.repository.findAll();
	}

	@Transactional(readOnly=true)	
	@Override
	@Cacheable(cacheNames="estrategias", key = "#nombre")
	public Estrategia getByNombre(String nombre) {
		return this.repository.findByNombre(nombre);
	}


	@Transactional
	@Override
	public Estrategia guardarEstrategia(EstrategiaDTO estrategiaDTO) {
		return this.repository.save(this.mapper.map(estrategiaDTO));
	}

}
