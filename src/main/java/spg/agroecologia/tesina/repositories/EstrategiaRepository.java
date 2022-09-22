package spg.agroecologia.tesina.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import spg.agroecologia.tesina.entities.Estrategia;

@Repository
public interface EstrategiaRepository extends CrudRepository<Estrategia, Long> {
	
	public Estrategia findByNombre(String nombre);

}
