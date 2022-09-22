package spg.agroecologia.tesina.servicesImpl;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import spg.agroecologia.tesina.entities.Estrategia;
import spg.agroecologia.tesina.repositories.EstrategiaRepository;
import spg.agroecologia.tesina.services.EstrategiaService;

@Service
@Transactional
public class EstrategiaServiceImpl implements EstrategiaService {

	@Autowired
	private EstrategiaRepository repository;
	
	@Override
	public List<Estrategia> getAllEstrategias() {
		return (List<Estrategia>) this.repository.findAll();
	}

	@Override
	public Estrategia getByNombre(String nombre) {
		return this.repository.findByNombre(nombre);
	}

}
