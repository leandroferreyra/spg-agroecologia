package spg.agroecologia.tesina.repositories;

import java.time.LocalDate;
import java.time.OffsetDateTime;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import spg.agroecologia.tesina.entities.Quinta;

@Repository
public interface QuintaRepository extends CrudRepository<Quinta, Long>{
	
	@Modifying
	@Query(value = "UPDATE Quinta SET fecha_ultima_visita = ?3, fecha_actualizacion = ?2 where id= ?1")
	void modificarFechaUltimaVisita(Long idQuinta, LocalDate fechaActualizacion, LocalDate fechaUltimaVisita);
	
}
