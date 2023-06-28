package spg.agroecologia.tesina.services;

import java.util.List;

import spg.agroecologia.tesina.dtos.requests.ParametroDTO;
import spg.agroecologia.tesina.dtos.requests.ParametroEnum;
import spg.agroecologia.tesina.entities.Parametro;

public interface ParametroService {
	
	public Parametro guardarParametro(ParametroDTO parametroDTO);
	
	public List<Parametro> getAllParametros();
	
	public Parametro getByNombre(String nombre);
	
	public Parametro getById(Long id);

}
