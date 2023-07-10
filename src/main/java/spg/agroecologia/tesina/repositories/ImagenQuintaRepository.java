package spg.agroecologia.tesina.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import spg.agroecologia.tesina.entities.ImagenQuinta;

@Repository
public interface ImagenQuintaRepository extends JpaRepository<ImagenQuinta, Long> {

}
