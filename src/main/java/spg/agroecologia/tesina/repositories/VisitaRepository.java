package spg.agroecologia.tesina.repositories;

import java.time.OffsetDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import spg.agroecologia.tesina.entities.Visita;

@Repository
public interface VisitaRepository extends CrudRepository<Visita, Long>{
	
	List<Visita> findByQuintaId(Long id);
	
}
