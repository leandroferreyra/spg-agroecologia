package spg.agroecologia.tesina.services;

import java.util.List;
import java.util.Optional;

import spg.agroecologia.tesina.dtos.requests.VisitaDTO;
import spg.agroecologia.tesina.entities.Quinta;
import spg.agroecologia.tesina.entities.Visita;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;


public interface VisitaService {
	
//	public List<Visita> getAllVisitas();
	
	public Visita getVisita(Long id) throws ResourceNotFoundExc;
	
	public void save(VisitaDTO visitaDTO) throws ResourceNotFoundExc;
	
	public void deleteVisitaByID(Long id) throws ResourceNotFoundExc;

	public List<Visita> getByQuintaID(Long quintaId) throws ResourceNotFoundExc;
	
	public Visita updateVisita(Visita visita);
	
}
