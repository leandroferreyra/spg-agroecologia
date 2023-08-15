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
import spg.agroecologia.tesina.entities.PrincipioAgroecologico;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.mappers.ParametroDTOToParametro;
import spg.agroecologia.tesina.mappers.ParametroToParametroResponse;
import spg.agroecologia.tesina.repositories.ParametroRepository;
import spg.agroecologia.tesina.repositories.PrincipioAgroecologicoRepository;
import spg.agroecologia.tesina.services.ParametroService;
import spg.agroecologia.tesina.validations.ParametroValidation;

@Service
public class ParametroServiceImpl implements ParametroService {

	@Autowired
	private ParametroRepository repository;
	
	@Autowired
	private ParametroDTOToParametro mapper;
	
	@Autowired
	private ParametroValidation parametroValidation;
	
	@Autowired
	private ParametroToParametroResponse mapParametroToParametroResponse;
	
	@Autowired
	private PrincipioAgroecologicoRepository principioAgroecologicoRepository;
	
	@Transactional
	@Override
	public ParametroResponse guardarParametro(ParametroDTO parametroDTO) throws BadRequestExc, ResourceNotFoundExc {
		if (StringUtils.isAllBlank(parametroDTO.getNombre())) {
			throw new BadRequestExc("Debe completar el nombre");
		}
		Optional<PrincipioAgroecologico> principio = this.principioAgroecologicoRepository.findById(parametroDTO.getPrincipioAgroecologico().longValue());
		if (!principio.isPresent()) {
			throw new ResourceNotFoundExc("No se encontró principio agroecológico");
		}
		Optional<Parametro> optParametro = this.repository.findByNombreAndPrincipioAgroecologico(parametroDTO.getNombre().trim(), principio.get());
		if (optParametro.isPresent()) {
			throw new BadRequestExc("Ese nombre de parámetro ya se encuentra para ese principio agroecológico.");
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
	public ParametroResponse getByNombre(String nombre) throws ResourceNotFoundExc {
		Optional<Parametro> optParam = this.repository.findByNombre(nombre);
		if (!optParam.isPresent()) {
			throw new ResourceNotFoundExc("No se encuentra estrategía con nombre: " + nombre);
		}
		return ParametroResponse.builder()
				.id(optParam.get().getId())
				.nombre(optParam.get().getNombre())
				.situacionEsperable(optParam.get().getSituacionEsperable())
				.habilitado(optParam.get().getHabilitado())
				.build();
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
		if (StringUtils.isAllBlank(parametroDTO.getNombre())) {
			throw new BadRequestExc("El nombre no debe ser vacío.");
		}
		Optional<Parametro> p = this.repository.findById(id);
		if (!p.isPresent()) {
			throw new ResourceNotFoundExc("No se encuentra el parámetro con id: " + id);
		}	
		Optional<PrincipioAgroecologico> principio = this.principioAgroecologicoRepository.findById(parametroDTO.getPrincipioAgroecologico().longValue());
		if (!principio.isPresent()) {
			throw new ResourceNotFoundExc("No se encontró principio agroecológico");
		}
		Optional<Parametro> optParametro = this.repository.findByNombreAndPrincipioAgroecologico(parametroDTO.getNombre(), principio.get());
		if (optParametro.isPresent() && !optParametro.get().getId().equals(id)) {
			throw new BadRequestExc("Ese nombre de parámetro ya se encuentra para ese principio agroecológico.");
		}
		p.get().setNombre(parametroDTO.getNombre());
		p.get().setSituacionEsperable(parametroDTO.getSituacionEsperable());
		p.get().setPrincipioAgroecologico(principio.get());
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
