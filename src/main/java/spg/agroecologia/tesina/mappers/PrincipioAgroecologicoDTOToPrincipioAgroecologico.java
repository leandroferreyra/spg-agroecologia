package spg.agroecologia.tesina.mappers;


import org.springframework.stereotype.Component;

import spg.agroecologia.tesina.dtos.requests.PrincipioAgroecologicoDTO;
import spg.agroecologia.tesina.entities.PrincipioAgroecologico;


@Component
public class PrincipioAgroecologicoDTOToPrincipioAgroecologico implements IMapper<PrincipioAgroecologicoDTO, PrincipioAgroecologico> {

	@Override
	public PrincipioAgroecologico map(PrincipioAgroecologicoDTO in) {
		PrincipioAgroecologico principio= new PrincipioAgroecologico();
		principio.setNombre(in.getNombre());
		principio.setHabilitado(Boolean.TRUE);
		return principio;
	}

}
