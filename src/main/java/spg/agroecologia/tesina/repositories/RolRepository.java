package spg.agroecologia.tesina.repositories;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import spg.agroecologia.tesina.entities.Rol;
import spg.agroecologia.tesina.enums.RolNombre;

@Repository
public interface RolRepository extends CrudRepository<Rol, Long> {
	
	Optional<Rol> findByNombre(RolNombre nombre);;

}
