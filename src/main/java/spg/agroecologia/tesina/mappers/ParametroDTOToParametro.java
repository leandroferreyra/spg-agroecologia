package spg.agroecologia.tesina.mappers;


import org.springframework.stereotype.Component;

import spg.agroecologia.tesina.dtos.requests.EstrategiaDTO;
import spg.agroecologia.tesina.dtos.requests.ParametroDTO;
import spg.agroecologia.tesina.dtos.requests.ParametroEnum;
import spg.agroecologia.tesina.entities.Estrategia;
import spg.agroecologia.tesina.entities.Parametro;


@Component
public class ParametroDTOToParametro implements IMapper<ParametroDTO, Parametro> {

	@Override
	public Parametro map(ParametroDTO in) {
		Parametro parametro= new Parametro();
		parametro.setNombre(in.getNombre());
		parametro.setHabilitado(Boolean.TRUE);
		return parametro;
	}

}
