package spg.agroecologia.tesina.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import spg.agroecologia.tesina.entities.Posicion;

@Repository
public interface PosicionRepository extends CrudRepository<Posicion, Long> {
	

}
