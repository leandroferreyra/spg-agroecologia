package spg.agroecologia.tesina.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import spg.agroecologia.tesina.entities.Quinta;

@Repository
public interface QuintaRepository extends CrudRepository<Quinta, Long>{

}
