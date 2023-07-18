package spg.agroecologia.tesina.servicesImpl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.dtos.requests.PosicionDTO;
import spg.agroecologia.tesina.dtos.responses.PosicionResponse;
import spg.agroecologia.tesina.entities.Posicion;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.mappers.PosicionDTOToPosicion;
import spg.agroecologia.tesina.repositories.PosicionRepository;
import spg.agroecologia.tesina.services.PosicionService;

@Slf4j
@Service
public class PosicionServiceImpl implements PosicionService {
	
	@Autowired
	private PosicionRepository posicionRepository;
	
	@Autowired
	private PosicionDTOToPosicion mapper;
	
	@Transactional(readOnly = true)
	@Override
	public List<PosicionResponse> getPosiciones() {
		List<Posicion> posiciones = (List<Posicion>) this.posicionRepository.findAll();
		return posiciones.stream().map(posicion -> PosicionResponse.builder()
				.id(posicion.getId())
				.nombre(posicion.getNombre())
				.habilitado(posicion.getHabilitado())
				.build()).collect(Collectors.toList());
	}

	@Transactional(readOnly = true)
	@Override
	public PosicionResponse getPosicion(Integer id) throws ResourceNotFoundExc {
		Optional<Posicion> opt = this.posicionRepository.findById(id.longValue());
		if (!opt.isPresent()) {
			throw new ResourceNotFoundExc("No se encuentra esa posición");
		}
		return PosicionResponse.builder().id(opt.get().getId()).nombre(opt.get().getNombre()).habilitado(opt.get().getHabilitado()).build();
	}

	@Transactional
	@Override
	public PosicionResponse save(PosicionDTO posicionDTO) throws BadRequestExc {
		if (StringUtils.isAllBlank(posicionDTO.getNombre())) {
			throw new BadRequestExc("Debe completar el nombre");
		}
		Optional<Posicion> optPosicion = this.posicionRepository.findByNombre(posicionDTO.getNombre().trim());
		if (optPosicion.isPresent()) {
			throw new BadRequestExc("Ya existe una posición con ese nombre");
		}
		Posicion posicion = this.posicionRepository.save(this.mapper.map(posicionDTO));
		return PosicionResponse.builder().id(posicion.getId()).nombre(posicion.getNombre()).habilitado(posicion.getHabilitado()).build();
	}

	@Transactional
	@Override
	public void updateStatus(Long id) throws BadRequestExc, ResourceNotFoundExc {
		if (id == null) {
			log.error("El parámetro 'ID' es obligatorio.");
			throw new BadRequestExc("El parámetro 'ID' es obligatorio.");
		}		
		Optional<Posicion> p = this.posicionRepository.findById(id);
		if (!p.isPresent()) {
			throw new ResourceNotFoundExc("No se encuentra la posición con id: " + id);
		}
		p.get().setHabilitado(!p.get().getHabilitado());
		this.posicionRepository.save(p.get());
	}
	
	@Transactional
	@Override
	public void updateNombre(Long id, PosicionDTO posicionDTO) throws BadRequestExc, ResourceNotFoundExc {
		if (id == null) {
			log.error("El parámetro 'ID' es obligatorio.");
			throw new BadRequestExc("El parámetro 'ID' es obligatorio.");
		}	
		if (StringUtils.isAllBlank(posicionDTO.getNombre())) {
			throw new BadRequestExc("El nombre no debe ser vacío.");
		}
		Optional<Posicion> p = this.posicionRepository.findById(id);
		if (!p.isPresent()) {
			throw new ResourceNotFoundExc("No se encuentra la posición con id: " + id);
		}	
		Optional<Posicion> optPosicion = this.posicionRepository.findByNombre(posicionDTO.getNombre().trim());
		if (optPosicion.isPresent()) {
			throw new BadRequestExc("Ya existe una posición con ese nombre");
		}
		p.get().setNombre(posicionDTO.getNombre().trim());
		this.posicionRepository.save(p.get());
	}
	
	

}
