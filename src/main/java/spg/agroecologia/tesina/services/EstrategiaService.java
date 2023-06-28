package spg.agroecologia.tesina.services;

import java.util.List;

import spg.agroecologia.tesina.dtos.requests.EstrategiaDTO;
import spg.agroecologia.tesina.entities.Estrategia;

public interface EstrategiaService {
	
	public Estrategia guardarEstrategia(EstrategiaDTO estrategiaDTO);
	
	public List<Estrategia> getAllEstrategias();
	
	public Estrategia getByNombre(String nombre);

}
