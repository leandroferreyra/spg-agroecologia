package spg.agroecologia.tesina.services;

import java.util.List;
import java.util.Optional;

import spg.agroecologia.tesina.dtos.requests.QuintaDTO;
import spg.agroecologia.tesina.dtos.responses.QuintaResponse;
import spg.agroecologia.tesina.entities.Quinta;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;


public interface QuintaService {
	
		
	public List<QuintaResponse> getAllQuintas();
	
	public Quinta getQuinta(Long id) throws ResourceNotFoundExc;
	
	public QuintaResponse saveQuinta(QuintaDTO t);
	
	public void updateQuintaByID(Quinta quinta); // PATCH

	public void updateQuinta(Quinta quinta, QuintaDTO quintaDTO); // PUT

	public void deleteQuintaByID(Long id) throws ResourceNotFoundExc;
	
	public boolean existsQuintaByID(Long id);

}
