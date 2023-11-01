package spg.agroecologia.tesina.repositories;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import spg.agroecologia.tesina.entities.Visita;

@Repository
public interface VisitaRepository extends CrudRepository<Visita, Long>{
	
	List<Visita> findByQuintaId(Long id);
	
//	@Modifying
//	@Query(value = "UPDATE Visita SET estadoVisita = ?3, fecha_actualizacion = ?2 where id= ?1")
//	void cerrarVisita(Long idVisita, OffsetDateTime fechaActualizacion, EstadoVisita estado);
//	
}
