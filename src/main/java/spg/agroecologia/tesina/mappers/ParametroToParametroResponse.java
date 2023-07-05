package spg.agroecologia.tesina.mappers;


import org.springframework.stereotype.Component;

import spg.agroecologia.tesina.dtos.responses.ParametroResponse;
import spg.agroecologia.tesina.dtos.responses.PrincipioAgroecologicoResponse;
import spg.agroecologia.tesina.entities.Parametro;


@Component
public class ParametroToParametroResponse implements IMapper<Parametro, ParametroResponse> {

	@Override
	public ParametroResponse map(Parametro in) {
		return ParametroResponse.builder()
				.id(in.getId())
				.nombre(in.getNombre())
				.situacionEsperable(in.getSituacionEsperable())
				.principioAgroecologico(PrincipioAgroecologicoResponse.builder()
																.id(in.getPrincipioAgroecologico().getId())
																.habilitado(in.getPrincipioAgroecologico().getHabilitado())
																.nombre(in.getPrincipioAgroecologico().getNombre())
																.build())
				.habilitado(in.getHabilitado())
				.build();
	}

}
