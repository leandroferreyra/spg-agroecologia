package spg.agroecologia.tesina.mappers;


import org.springframework.stereotype.Component;

import spg.agroecologia.tesina.dtos.responses.PrincipioAgroecologicoResponse;
import spg.agroecologia.tesina.entities.PrincipioAgroecologico;


@Component
public class PrincipioAgroecologicoResponseToPrincipioAgroecologico implements IMapper<PrincipioAgroecologicoResponse, PrincipioAgroecologico> {

	@Override
	public PrincipioAgroecologico map(PrincipioAgroecologicoResponse in) {
		PrincipioAgroecologico principio= new PrincipioAgroecologico();
		principio.setId(in.getId());
		principio.setNombre(in.getNombre().trim());
		principio.setHabilitado(in.getHabilitado());
		return principio;
	}

}
