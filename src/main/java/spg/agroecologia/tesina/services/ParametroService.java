package spg.agroecologia.tesina.services;

import java.util.List;

import spg.agroecologia.tesina.dtos.requests.ParametroDTO;
import spg.agroecologia.tesina.dtos.responses.ParametroResponse;
import spg.agroecologia.tesina.entities.Parametro;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;

public interface ParametroService {
	
	public ParametroResponse guardarParametro(ParametroDTO parametroDTO) throws BadRequestExc, ResourceNotFoundExc;
	
	public List<ParametroResponse> getAllParametros();
	
	public List<ParametroResponse> getParametrosHabilitados();
	
	public ParametroResponse getByNombre(String nombre) throws ResourceNotFoundExc;
	
	public Parametro getById(Long id);
	
	public void updateStatus(Long id) throws BadRequestExc, ResourceNotFoundExc;
	
	public void update(Long id, ParametroDTO parametroDTO) throws BadRequestExc, ResourceNotFoundExc;

}
