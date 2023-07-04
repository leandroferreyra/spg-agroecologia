package spg.agroecologia.tesina.mappers;


import org.springframework.stereotype.Component;

import spg.agroecologia.tesina.dtos.responses.ParametroResponse;
import spg.agroecologia.tesina.entities.Parametro;


@Component
public class ParametroToParametroResponse implements IMapper<Parametro, ParametroResponse> {

	@Override
	public ParametroResponse map(Parametro in) {
		return ParametroResponse.builder()
				.id(in.getId())
				.nombre(in.getNombre())
				.habilitado(in.getHabilitado())
				.build();
	}

}
