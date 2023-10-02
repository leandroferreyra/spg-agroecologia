package spg.agroecologia.tesina.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import spg.agroecologia.tesina.entities.ImagenHome;

@Repository
public interface ImagenHomeRepository extends JpaRepository<ImagenHome, Long> {

}
