package spg.agroecologia.tesina.servicesImpl;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import spg.agroecologia.tesina.entities.Visita;
import spg.agroecologia.tesina.repositories.VisitaRepository;
import spg.agroecologia.tesina.services.VisitaService;

@Service
@Transactional
public class VisitaServiceImpl implements VisitaService{
	
	@Autowired
	private VisitaRepository repository;

//	@Override
//	public List<Visita> getAllVisitas() {
//		return (List<Visita>) this.repository.findAll();
//	}

	@Override
	public Optional<Visita> getVisita(Long id) {
		return this.repository.findById(id);
	}

	@Override
	public Visita saveVisita(Visita t) {
		return this.repository.save(t);
	}

	@Override
	public void deleteVisitaByID(Long id) {
		this.repository.deleteById(id);
	}

	@Override
	public List<Visita> getByQuintaID(Long quintaId) {
		return this.repository.findByQuintaId(quintaId);
	}

	@Override
	public Visita updateVisita(Visita visita) {
		visita.setFechaActualizacion(OffsetDateTime.now());
		return this.repository.save(visita);
	}

}
