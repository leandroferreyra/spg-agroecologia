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
import spg.agroecologia.tesina.dtos.requests.PosicionDTO;
import spg.agroecologia.tesina.dtos.requests.PrincipioAgroecologicoDTO;
import spg.agroecologia.tesina.dtos.responses.ParametroResponse;
import spg.agroecologia.tesina.dtos.responses.PosicionResponse;
import spg.agroecologia.tesina.dtos.responses.PrincipioAgroecologicoResponse;
import spg.agroecologia.tesina.entities.Parametro;
import spg.agroecologia.tesina.entities.Posicion;
import spg.agroecologia.tesina.entities.PrincipioAgroecologico;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.mappers.ParametroDTOToParametro;
import spg.agroecologia.tesina.mappers.ParametroToParametroResponse;
import spg.agroecologia.tesina.mappers.PrincipioAgroecologicoDTOToPrincipioAgroecologico;
import spg.agroecologia.tesina.repositories.ParametroRepository;
import spg.agroecologia.tesina.repositories.PrincipioAgroecologicoRepository;
import spg.agroecologia.tesina.services.ParametroService;
import spg.agroecologia.tesina.services.PrincipioAgroecologicoService;
import spg.agroecologia.tesina.validations.ParametroValidation;

@Slf4j
@Service
@Transactional
public class PrincipioAgroecologicoServiceImpl implements PrincipioAgroecologicoService {
	
	@Autowired
	private PrincipioAgroecologicoRepository repository;

	@Autowired
	private PrincipioAgroecologicoDTOToPrincipioAgroecologico mapper;
	
	@Transactional(readOnly=true)	
	@Override
	public List<PrincipioAgroecologicoResponse> getPrincipiosAgroecologicos() {
		List<PrincipioAgroecologico> principios =  (List<PrincipioAgroecologico>) this.repository.findAll();
	    return principios.stream()
               			.map(principio -> PrincipioAgroecologicoResponse.builder()
               					.id(principio.getId())
               					.nombre(principio.getNombre())
               					.habilitado(principio.getHabilitado())
               					.build())
               			.collect(Collectors.toList());
	}

	@Transactional(readOnly = true)
	@Override
	public List<PrincipioAgroecologicoResponse> getPrincipiosAgroecologicosHabilitados() {
		List<PrincipioAgroecologico> principios =  (List<PrincipioAgroecologico>) this.repository.findAll();
	    return principios.stream()
	    				.filter(principio -> principio.getHabilitado())
	    				.map(principio -> PrincipioAgroecologicoResponse.builder()
               					.id(principio.getId())
               					.nombre(principio.getNombre())
               					.habilitado(principio.getHabilitado())
               					.build())
               			.collect(Collectors.toList());
	}

	@Transactional(readOnly = true)
	@Override
	public PrincipioAgroecologicoResponse getPrincipio(Integer id) throws ResourceNotFoundExc {
		Optional<PrincipioAgroecologico> opt = this.repository.findById(id.longValue());
		if (!opt.isPresent()) {
			throw new ResourceNotFoundExc("No se encuentra principio.");
		}
		return PrincipioAgroecologicoResponse.builder().id(opt.get().getId()).nombre(opt.get().getNombre()).habilitado(opt.get().getHabilitado()).build();
	}

	@Transactional
	@Override
	public void updateStatus(Long id) throws BadRequestExc, ResourceNotFoundExc {
		if (id == null) {
			log.error("El parámetro 'ID' es obligatorio.");
			throw new BadRequestExc("El parámetro 'ID' es obligatorio.");
		}		
		Optional<PrincipioAgroecologico> p = this.repository.findById(id);
		if (!p.isPresent()) {
			throw new ResourceNotFoundExc("No se encuentra el principio con id: " + id);
		}
		p.get().setHabilitado(!p.get().getHabilitado());
		this.repository.save(p.get());
	}

	@Transactional
	@Override
	public void updateNombre(Long id, PrincipioAgroecologicoDTO principioAgroecologicoDTO) throws BadRequestExc, ResourceNotFoundExc {
		if (id == null) {
			log.error("El parámetro 'ID' es obligatorio.");
			throw new BadRequestExc("El parámetro 'ID' es obligatorio.");
		}	
		Optional<PrincipioAgroecologico> p = this.repository.findById(id);
		if (!p.isPresent()) {
			throw new ResourceNotFoundExc("No se encuentra el principio con id: " + id);
		}	
		p.get().setNombre(principioAgroecologicoDTO.getNombre());
		this.repository.save(p.get());
	}

	@Override
	public PrincipioAgroecologicoResponse save(PrincipioAgroecologicoDTO principioAgroecologicoDTO)
			throws BadRequestExc {
		if (StringUtils.isAllBlank(principioAgroecologicoDTO.getNombre())) {
			throw new BadRequestExc("Debe completar el nombre");
		}
		PrincipioAgroecologico principio= this.repository.save(this.mapper.map(principioAgroecologicoDTO));
		return PrincipioAgroecologicoResponse.builder()
				.id(principio.getId())
				.nombre(principio.getNombre())
				.habilitado(principio.getHabilitado())
				.build();
	}

}
