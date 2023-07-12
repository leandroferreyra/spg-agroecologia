package spg.agroecologia.tesina.repositories;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import spg.agroecologia.tesina.entities.Parametro;
import spg.agroecologia.tesina.entities.PrincipioAgroecologico;

@Repository
public interface ParametroRepository extends CrudRepository<Parametro, Long> {
	
	public Optional<Parametro> findByNombre(String nombre);
	
	public Optional<Parametro> findByNombreAndPrincipioAgroecologico(String nombre, PrincipioAgroecologico principio);
	
	public void deleteById(Integer id);

}
