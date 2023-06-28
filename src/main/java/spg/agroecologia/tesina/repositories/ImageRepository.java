package spg.agroecologia.tesina.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import spg.agroecologia.tesina.entities.ImageModel;

@Repository
public interface ImageRepository extends JpaRepository<ImageModel, Long> {
	
	public final static String DELETE_IMAGE_BY_QUINTA = "DELETE FROM ImageModel a where a.idQuinta = :idQuinta";

	Optional<ImageModel> findByIdQuinta(Long idQuinta);

	@Modifying
	@Query(DELETE_IMAGE_BY_QUINTA)
	void deleteByIdQuinta(@Param("idQuinta") Long idQuinta);

}
