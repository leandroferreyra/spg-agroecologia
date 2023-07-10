package spg.agroecologia.tesina.repositories;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import spg.agroecologia.tesina.entities.ImagenVisita;

@Repository
public interface ImagenVisitaRepository extends JpaRepository<ImagenVisita, Long> {
	

}
