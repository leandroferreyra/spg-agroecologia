package spg.agroecologia.tesina.servicesImpl;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import spg.agroecologia.tesina.dtos.requests.VisitaDTO;
import spg.agroecologia.tesina.dtos.requests.VisitaParametroDTO;
import spg.agroecologia.tesina.dtos.responses.ResponseDTO;
import spg.agroecologia.tesina.entities.Parametro;
import spg.agroecologia.tesina.entities.Quinta;
import spg.agroecologia.tesina.entities.Visita;
import spg.agroecologia.tesina.entities.VisitaParametro;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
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

	@Transactional(readOnly=true)	
	@Override
	public Visita getVisita(Long id) throws ResourceNotFoundExc {
		Optional<Visita> opt = this.repository.findById(id);
		if (!opt.isPresent()) {
			throw new ResourceNotFoundExc("No se encontró la visita con id " + id);
		}
		return opt.get();
	}

	@Transactional
	@Override
	public void save(VisitaDTO visitaDTO) throws ResourceNotFoundExc {
		Quinta quinta = this.quintaService.getQuinta(visitaDTO.getQuintaId());
		
        // Mapear los datos de los parámetros
    	
		Visita visita = new Visita();

    	for (Map.Entry<String, VisitaParametroDTO> entry : visitaDTO.getParametros().entrySet()) {
            String parametroNombre = entry.getKey();
            VisitaParametroDTO parametroValorDTO = entry.getValue();

            Parametro parametro = parametroService.getByNombre(parametroNombre);
            if (parametro == null) {
                // TODO tirar error
            }
            // Crear el objeto VisitaParametro y establecer sus valores
            VisitaParametro visitaParametro = new VisitaParametro();
            visitaParametro.setNombre(parametroNombre);
            visitaParametro.setVisita(visita);
            visitaParametro.setParametro(parametro);
            visitaParametro.setComentarios(parametroValorDTO.getComentarios());
            visitaParametro.setAspiracionesFamiliares(parametroValorDTO.getAspiracionesFamiliares());
            visitaParametro.setSugerencias(parametroValorDTO.getSugerencias());
            visitaParametro.setCumple(parametroValorDTO.isCumple());

            visita.getParametros().add(visitaParametro);
        }
    	
		visita.setQuinta(quinta);
		visita.setFechaCreacion(OffsetDateTime.now());
		visita.setFechaActualizacion(OffsetDateTime.now());
		visita.setUsuarioOperacion(visitaDTO.getUsuarioOperacion());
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
	public List<Visita> getByQuintaID(Long quintaId) throws ResourceNotFoundExc {
		if (!quintaService.existsQuintaByID(quintaId)) {
			throw new ResourceNotFoundExc("No existe quinta con ID: " + quintaId);
		}
		return this.repository.findByQuintaId(quintaId);
	}

	@Transactional
	@Override
	public Visita updateVisita(Visita visita) {
		visita.setFechaActualizacion(OffsetDateTime.now());
		return this.repository.save(visita);
	}

}
