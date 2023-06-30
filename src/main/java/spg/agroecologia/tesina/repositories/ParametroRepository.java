package spg.agroecologia.tesina.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import spg.agroecologia.tesina.entities.Parametro;

@Repository
public interface ParametroRepository extends CrudRepository<Parametro, Long> {
	
	public Parametro findByNombre(String nombre);
	
	public void deleteById(Integer id);

}
