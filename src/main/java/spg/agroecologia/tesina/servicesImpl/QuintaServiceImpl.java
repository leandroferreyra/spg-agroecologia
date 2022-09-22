package spg.agroecologia.tesina.servicesImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import spg.agroecologia.tesina.dtos.requests.QuintaDTO;
import spg.agroecologia.tesina.entities.Quinta;
import spg.agroecologia.tesina.mappers.QuintaDTOToQuinta;
import spg.agroecologia.tesina.repositories.QuintaRepository;
import spg.agroecologia.tesina.services.QuintaService;

@Service
@Transactional
public class QuintaServiceImpl implements QuintaService{
	
	@Autowired
	private QuintaRepository quintaRepository;
	
	@Autowired
	private QuintaDTOToQuinta quintaMapper;

	@Override
	public List<Quinta> getAllQuintas() {
		return (List<Quinta>) this.quintaRepository.findAll();
	}

	@Override
	public Optional<Quinta> getQuinta(Long id) {
		return this.quintaRepository.findById(id);
	}

	@Override
	public Quinta saveQuinta(QuintaDTO t) {
		return this.quintaRepository.save(this.quintaMapper.map(t));
	}

	@Override
	public void deleteQuintaByID(Long id) {
		this.quintaRepository.deleteById(id);
	}

	@Override
	public boolean existsQuintaByID(Long id) {
		return this.quintaRepository.existsById(id);
	}

}
