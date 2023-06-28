package spg.agroecologia.tesina.mappers;


import org.springframework.stereotype.Component;

import spg.agroecologia.tesina.dtos.requests.EstrategiaDTO;
import spg.agroecologia.tesina.entities.Estrategia;


@Component
public class EstrategiaDTOToEstrategia implements IMapper<EstrategiaDTO, Estrategia> {

	@Override
	public Estrategia map(EstrategiaDTO in) {
		Estrategia estrategia = new Estrategia();
		estrategia.setNombre(in.getNombre());
		estrategia.setSituacionEsperable(in.getSituacionEsperable());
		return estrategia;
	}

}
