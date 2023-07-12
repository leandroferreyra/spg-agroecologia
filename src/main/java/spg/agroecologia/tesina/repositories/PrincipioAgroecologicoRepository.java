package spg.agroecologia.tesina.repositories;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import spg.agroecologia.tesina.entities.PrincipioAgroecologico;

@Repository
public interface PrincipioAgroecologicoRepository extends CrudRepository<PrincipioAgroecologico, Long> {
	
	Optional<PrincipioAgroecologico> findByNombre(String nombre);;

}
