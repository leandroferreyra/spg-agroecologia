package spg.agroecologia.tesina.services;

import java.util.List;

import spg.agroecologia.tesina.dtos.requests.PosicionDTO;
import spg.agroecologia.tesina.dtos.requests.PrincipioAgroecologicoDTO;
import spg.agroecologia.tesina.dtos.responses.PosicionResponse;
import spg.agroecologia.tesina.dtos.responses.PrincipioAgroecologicoResponse;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;

public interface PrincipioAgroecologicoService {
	
	public List<PrincipioAgroecologicoResponse> getPrincipiosAgroecologicos();
	
	public List<PrincipioAgroecologicoResponse> getPrincipiosAgroecologicosHabilitados();
	
	public PrincipioAgroecologicoResponse getPrincipio(Integer id) throws ResourceNotFoundExc;
	
	public PrincipioAgroecologicoResponse save(PrincipioAgroecologicoDTO principioAgroecologicoDTO) throws BadRequestExc;
	
	public void updateStatus(Long id) throws BadRequestExc, ResourceNotFoundExc;
	
	public void updateNombre(Long id, PrincipioAgroecologicoDTO principioAgroecologicoDTO) throws BadRequestExc, ResourceNotFoundExc;

	
}
