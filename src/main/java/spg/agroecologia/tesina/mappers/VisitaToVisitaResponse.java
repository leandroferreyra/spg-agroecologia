package spg.agroecologia.tesina.mappers;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import spg.agroecologia.tesina.dtos.responses.VisitaParametroResponse;
import spg.agroecologia.tesina.dtos.responses.VisitaResponse;
import spg.agroecologia.tesina.entities.Visita;

@Component
public class VisitaToVisitaResponse implements IMapper<Visita, VisitaResponse> {
	
	@Autowired
	private QuintaToQuintaResponse mapQuintaToQuintaResponse;
	
	@Autowired
	private ParametroToParametroResponse mapParametroToParametroResponse;

	@Override
	public VisitaResponse map(Visita in) {
		List<VisitaParametroResponse> visitasParametroResponse = (List<VisitaParametroResponse>) in.getParametros().stream()
        			.map(visitaParametro -> VisitaParametroResponse.builder()
	                   .id(visitaParametro.getId())
	                   .nombre(visitaParametro.getNombre())
	                   .aspiracionesFamiliares(visitaParametro.getAspiracionesFamiliares())
	                   .comentarios(visitaParametro.getComentarios())
	                   .sugerencias(visitaParametro.getSugerencias())
	                   .cumple(visitaParametro.isCumple())
	                   .parametro(this.mapParametroToParametroResponse.map(visitaParametro.getParametro()))
	                   .build())
        			.collect(Collectors.toList());
		
		VisitaResponse response = new VisitaResponse();
		response.setId(in.getId());
		response.setVisitaParametrosResponse(visitasParametroResponse);
		response.setFechaActualizacion(in.getFechaActualizacion());
		response.setFechaCreacion(in.getFechaCreacion());
		response.setFechaVisita(in.getFechaVisita());
		response.setUsuarioOperacion(in.getUsuarioOperacion());
		response.setUsuariosResponse(Collections.emptyList()); //TODO cambiar esto
		response.setQuintaResponse(this.mapQuintaToQuintaResponse.map(in.getQuinta()));
		
		return response;
	}

}
