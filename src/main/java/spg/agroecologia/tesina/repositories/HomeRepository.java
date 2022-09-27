package spg.agroecologia.tesina.repositories;


import spg.agroecologia.tesina.entities.Home;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HomeRepository extends CrudRepository<Home, Long>{

}
