package spg.agroecologia.tesina.services;

import java.util.List;
import java.util.Optional;

import spg.agroecologia.tesina.dtos.requests.QuintaDTO;
import spg.agroecologia.tesina.entities.Quinta;


public interface QuintaService {
	
		
	public List<Quinta> getAllQuintas();
	
	public Optional<Quinta> getQuinta(Long id);
	
	public Quinta saveQuinta(QuintaDTO t);
	
	public Quinta updateQuintaByID(Quinta quinta);
	
	public void deleteQuintaByID(Long id);
	
	public boolean existsQuintaByID(Long id);

}
