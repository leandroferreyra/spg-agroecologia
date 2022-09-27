package spg.agroecologia.tesina.services;

import java.util.List;
import java.util.Optional;

import spg.agroecologia.tesina.entities.Visita;


public interface VisitaService {
	
//	public List<Visita> getAllVisitas();
	
	public Optional<Visita> getVisita(Long id);
	
	public Visita saveVisita(Visita t);
	
	public void deleteVisitaByID(Long id);

	public List<Visita> getByQuintaID(Long quintaId);
	
	public Visita updateVisita(Visita visita);
	
}
