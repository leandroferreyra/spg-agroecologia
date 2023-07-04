package spg.agroecologia.tesina.servicesImpl;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import spg.agroecologia.tesina.dtos.requests.VisitaDTO;
import spg.agroecologia.tesina.dtos.requests.VisitaParametroDTO;
import spg.agroecologia.tesina.dtos.responses.QuintaResponse;
import spg.agroecologia.tesina.dtos.responses.VisitaResponse;
import spg.agroecologia.tesina.entities.Parametro;
import spg.agroecologia.tesina.entities.Quinta;
import spg.agroecologia.tesina.entities.Visita;
import spg.agroecologia.tesina.entities.VisitaParametro;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.mappers.QuintaResponseToQuinta;
import spg.agroecologia.tesina.mappers.VisitaToVisitaResponse;
import spg.agroecologia.tesina.repositories.VisitaRepository;
import spg.agroecologia.tesina.services.ParametroService;
import spg.agroecologia.tesina.services.QuintaService;
import spg.agroecologia.tesina.services.VisitaService;

@Service
@Transactional
public class VisitaServiceImpl implements VisitaService{
	
	@Autowired
	private VisitaRepository repository;
	
	@Autowired
	private ParametroService parametroService;
	
	@Autowired
	private QuintaService quintaService;
	
	@Autowired
	private QuintaResponseToQuinta responseToQuinta;
	
	@Autowired
	private VisitaToVisitaResponse mapVisitaToVisitaResponse;

	@Transactional(readOnly=true)	
	@Override
	public VisitaResponse getVisita(Long id) throws ResourceNotFoundExc {
		Optional<Visita> opt = this.repository.findById(id);
		if (!opt.isPresent()) {
			throw new ResourceNotFoundExc("No se encontró la visita con id " + id);
		}
		
		return mapVisitaToVisitaResponse.map(opt.get());
	}

	@Transactional
	@Override
	public void save(VisitaDTO visitaDTO) throws ResourceNotFoundExc {
		QuintaResponse quintaResponse = this.quintaService.getQuinta(visitaDTO.getQuintaId().longValue());
		
		Visita visita = new Visita();
		visita.setFechaVisita(visitaDTO.getFechaVisita());
		visita.setQuinta(this.responseToQuinta.map(quintaResponse));
		visita.setFechaCreacion(OffsetDateTime.now());
		visita.setFechaActualizacion(OffsetDateTime.now());
		visita.setUsuarioOperacion(visitaDTO.getUsuarioOperacion());
		
		visitaDTO.getParametros().stream().forEach(visitaParametroDTO -> {
			Parametro parametro = parametroService.getById(visitaParametroDTO.getParametroId().longValue());
			VisitaParametro visitaParametro = new VisitaParametro();
			visitaParametro.setNombre(parametro.getNombre());
			visitaParametro.setVisita(visita);
			visitaParametro.setParametro(parametro);
			visitaParametro.setComentarios(visitaParametroDTO.getComentarios());
			visitaParametro.setAspiracionesFamiliares(visitaParametroDTO.getAspiracionesFamiliares());
			visitaParametro.setSugerencias(visitaParametroDTO.getSugerencias());
			visitaParametro.setCumple(visitaParametroDTO.isCumple());
			visita.getParametros().add(visitaParametro);
		});
		
		
//    	for (Map.Entry<String, VisitaParametroDTO> entry : visitaDTO.getParametros().entrySet()) {
//            String parametroNombre = entry.getKey();
//            VisitaParametroDTO parametroValorDTO = entry.getValue();
//
//            Parametro parametro = parametroService.getByNombre(parametroNombre);
//            if (parametro == null) {
//            }
//            VisitaParametro visitaParametro = new VisitaParametro();
//            visitaParametro.setNombre(parametroNombre);
//            visitaParametro.setVisita(visita);
//            visitaParametro.setParametro(parametro);
//            visitaParametro.setComentarios(parametroValorDTO.getComentarios());
//            visitaParametro.setAspiracionesFamiliares(parametroValorDTO.getAspiracionesFamiliares());
//            visitaParametro.setSugerencias(parametroValorDTO.getSugerencias());
//            visitaParametro.setCumple(parametroValorDTO.isCumple());
//
//            visita.getParametros().add(visitaParametro);
//        }

		this.repository.save(visita);
	}

	@Transactional
	@Override
	public void deleteVisitaByID(Long id) throws ResourceNotFoundExc {
		Optional<Visita> opt = this.repository.findById(id);
		if (!opt.isPresent()) {
			throw new ResourceNotFoundExc("No se encontró la visita con id " + id);
		}
		this.repository.deleteById(id);
	}

	@Transactional(readOnly=true)	
	@Override
	public List<VisitaResponse> getByQuintaID(Long quintaId) throws ResourceNotFoundExc {
		if (!quintaService.existsQuintaByID(quintaId)) {
			throw new ResourceNotFoundExc("No existe quinta con ID: " + quintaId);
		}
		List<Visita> visitas =  this.repository.findByQuintaId(quintaId);
		return visitas.stream().map(visita -> this.mapVisitaToVisitaResponse.map(visita)).collect(Collectors.toList());
	}

	@Transactional
	@Override
	public void updateVisita(Visita visita) {
		visita.setFechaActualizacion(OffsetDateTime.now());
		this.repository.save(visita);
	}

}
