package spg.agroecologia.tesina.services;

import java.util.List;

import spg.agroecologia.tesina.dtos.requests.EstrategiaDTO;
import spg.agroecologia.tesina.entities.Estrategia;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;

public interface EstrategiaService {
	
	public void guardarEstrategia(EstrategiaDTO estrategiaDTO);
	
	public List<Estrategia> getAllEstrategias();
	
	public Estrategia getByNombre(String nombre) throws ResourceNotFoundExc, BadRequestExc;

}
