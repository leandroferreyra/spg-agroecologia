package spg.agroecologia.tesina.repositories;

import java.time.OffsetDateTime;
import java.util.Optional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import spg.agroecologia.tesina.entities.Usuario;

@Repository
public interface UsuarioRepository extends CrudRepository<Usuario, Long>{
	
	Optional<Usuario> findByEmail(String email);
	
	boolean existsByEmail(String email);
	
	@Modifying
	@Query(value = "UPDATE Usuario SET estado = 1, fecha_actualizacion = ?2 where id= ?1")
	void activarUsuario(Long id, OffsetDateTime date);
	
	@Modifying
	@Query(value = "UPDATE Usuario SET estado = 0, fecha_actualizacion = ?2 where id= ?1")
	void desactivarUsuario(Long id, OffsetDateTime date);
	
	

}
