package spg.agroecologia.tesina.mappers;


import org.springframework.stereotype.Component;

import spg.agroecologia.tesina.dtos.requests.PosicionDTO;
import spg.agroecologia.tesina.entities.Posicion;


@Component
public class PosicionDTOToPosicion implements IMapper<PosicionDTO, Posicion> {

	@Override
	public Posicion map(PosicionDTO in) {
		Posicion posicion= new Posicion();
		posicion.setNombre(in.getNombre());
		posicion.setHabilitado(Boolean.TRUE);
		return posicion;
	}

}
