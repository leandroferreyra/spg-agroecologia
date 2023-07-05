package spg.agroecologia.tesina.servicesImpl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.dtos.requests.ParametroDTO;
import spg.agroecologia.tesina.dtos.responses.ParametroResponse;
import spg.agroecologia.tesina.entities.Parametro;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.mappers.ParametroDTOToParametro;
import spg.agroecologia.tesina.mappers.ParametroToParametroResponse;
import spg.agroecologia.tesina.repositories.ParametroRepository;
import spg.agroecologia.tesina.services.ParametroService;
import spg.agroecologia.tesina.validations.ParametroValidation;

@Slf4j
@Service
@Transactional
public class ParametroServiceImpl implements ParametroService {

	@Autowired
	private ParametroRepository repository;
	
	@Autowired
	private ParametroDTOToParametro mapper;
	
	@Autowired
	private ParametroValidation parametroValidation;
	
	@Autowired
	private ParametroToParametroResponse mapParametroToParametroResponse;
	
	@Transactional
	@Override
	public ParametroResponse guardarParametro(ParametroDTO parametroDTO) throws BadRequestExc, ResourceNotFoundExc {
		if (StringUtils.isAllBlank(parametroDTO.getNombre())) {
			throw new BadRequestExc("Debe completar el nombre");
		}
		Parametro param = this.repository.save(this.mapper.map(parametroDTO));
		return mapParametroToParametroResponse.map(param);
	}

	@Transactional(readOnly=true)	
	@Override
	public List<ParametroResponse> getAllParametros() {
		List<Parametro> parametros =  (List<Parametro>) this.repository.findAll();
	    return parametros.stream()
               			.map(parametro -> mapParametroToParametroResponse.map(parametro))
               			.collect(Collectors.toList());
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
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Parametro no encontrado"));
	}

	@Transactional
	@Override
	public void updateStatus(Long id) throws BadRequestExc, ResourceNotFoundExc {
		this.parametroValidation.validateID(id);
		Optional<Parametro> p = this.repository.findById(id);
		if (!p.isPresent()) {
			throw new ResourceNotFoundExc("No se encuentra el parámetro con id: " + id);
		}
		p.get().setHabilitado(!p.get().getHabilitado());
		this.repository.save(p.get());
	}

	@Transactional
	@Override
	public void update(Long id, ParametroDTO parametroDTO) throws BadRequestExc, ResourceNotFoundExc {
		this.parametroValidation.validateID(id);
		Optional<Parametro> p = this.repository.findById(id);
		if (!p.isPresent()) {
			throw new ResourceNotFoundExc("No se encuentra el parámetro con id: " + id);
		}	
		p.get().setNombre(parametroDTO.getNombre());
		p.get().setSituacionEsperable(parametroDTO.getSituacionEsperable());
		// buscar el principip por el id y agregarlo.
//		p.get().setPrincipioAgroecologico(parametroDTO.getPrincipioAgroecologico());
		this.repository.save(p.get());
		
	}

	@Transactional(readOnly = true)
	@Override
	public List<ParametroResponse> getParametrosHabilitados() {
		List<Parametro> parametros =  (List<Parametro>) this.repository.findAll();
	    return parametros.stream()
	    				.filter(parametro -> parametro.getHabilitado())
               			.map(parametro -> mapParametroToParametroResponse.map(parametro))
               			.collect(Collectors.toList());
	}

}
