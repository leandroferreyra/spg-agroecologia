package spg.agroecologia.tesina.mappers;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import spg.agroecologia.tesina.dtos.requests.ParametroDTO;
import spg.agroecologia.tesina.dtos.responses.PrincipioAgroecologicoResponse;
import spg.agroecologia.tesina.entities.Parametro;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.services.PrincipioAgroecologicoService;


@Component
public class ParametroDTOToParametro implements IMapper<ParametroDTO, Parametro> {

	@Autowired
	private PrincipioAgroecologicoResponseToPrincipioAgroecologico responseToEntity;
	
	@Autowired
	private PrincipioAgroecologicoService service;
	
	@Override
	public Parametro map(ParametroDTO in) throws ResourceNotFoundExc {
		Parametro parametro= new Parametro();
		parametro.setNombre(in.getNombre().trim());
		parametro.setSituacionEsperable(in.getSituacionEsperable());
		PrincipioAgroecologicoResponse response = service.getPrincipio(in.getPrincipioAgroecologico());
		parametro.setPrincipioAgroecologico(responseToEntity.map(response));
		parametro.setHabilitado(Boolean.TRUE);
		return parametro;
	}

}
