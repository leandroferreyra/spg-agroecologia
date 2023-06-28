package spg.agroecologia.tesina.servicesImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.dtos.requests.EstrategiaDTO;
import spg.agroecologia.tesina.dtos.requests.ParametroDTO;
import spg.agroecologia.tesina.entities.Estrategia;
import spg.agroecologia.tesina.entities.Parametro;
import spg.agroecologia.tesina.mappers.EstrategiaDTOToEstrategia;
import spg.agroecologia.tesina.mappers.ParametroDTOToParametro;
import spg.agroecologia.tesina.repositories.EstrategiaRepository;
import spg.agroecologia.tesina.repositories.ParametroRepository;
import spg.agroecologia.tesina.services.EstrategiaService;
import spg.agroecologia.tesina.services.ParametroService;

@Slf4j
@Service
@Transactional
public class ParametroServiceImpl implements ParametroService {

	@Autowired
	private ParametroRepository repository;
	
	@Autowired
	private ParametroDTOToParametro mapper;
	
	@Transactional
	@Override
	public Parametro guardarParametro(ParametroDTO parametroDTO) {
		return this.repository.save(this.mapper.map(parametroDTO));
	}

	@Transactional(readOnly=true)	
	@Override
	public List<Parametro> getAllParametros() {
		return (List<Parametro>) this.repository.findAll();
	}

	@Transactional(readOnly=true)	
	@Override
	@Cacheable(cacheNames="parametros", key = "#nombre")
	public Parametro getByNombre(String nombre) {
		return this.repository.findByNombre(nombre);
	}

	@Transactional(readOnly = true)
	@Override
	public Parametro getById(Long id) {
//		Optional<Parametro> parametroOpt =  this.repository.findById(id);
//		if (parametroOpt.isPresent()) {
//			return parametroOpt.get();
//		}
//		return null;
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Parametro no encontrado"));
	}

}
