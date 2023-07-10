package spg.agroecologia.tesina.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import spg.agroecologia.tesina.entities.ImagenQuinta;

@Repository
public interface ImagenQuintaRepository extends JpaRepository<ImagenQuinta, Long> {
	
//	public final static String DELETE_IMAGE_BY_QUINTA = "DELETE FROM ImageModel a where a.idQuinta = :idQuinta";
//
//	Optional<ImagenQuinta> findByIdQuinta(Long idQuinta);
//
//	@Modifying
//	@Query(DELETE_IMAGE_BY_QUINTA)
//	void deleteByIdQuinta(@Param("idQuinta") Long idQuinta);
	
	

}
