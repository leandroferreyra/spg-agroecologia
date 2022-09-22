package spg.agroecologia.tesina.services;

import java.util.List;

import spg.agroecologia.tesina.entities.Estrategia;

public interface EstrategiaService {
	
	public List<Estrategia> getAllEstrategias();
	
	public Estrategia getByNombre(String nombre);

}
