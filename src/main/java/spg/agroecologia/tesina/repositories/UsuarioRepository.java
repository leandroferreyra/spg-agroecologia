package spg.agroecologia.tesina.repositories;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import spg.agroecologia.tesina.entities.Usuario;

@Repository
public interface UsuarioRepository extends CrudRepository<Usuario, Long>{
	
	public Usuario findByEmail(String email);
	
//	public Usuario findByEmailAndPassword(String email, String password);

}
