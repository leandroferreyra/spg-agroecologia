package spg.agroecologia.tesina.services;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.web.multipart.MultipartFile;

import spg.agroecologia.tesina.dtos.requests.QuintaDTO;
import spg.agroecologia.tesina.dtos.responses.QuintaResponse;
import spg.agroecologia.tesina.entities.Quinta;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;


public interface QuintaService {
	
		
	public List<QuintaResponse> getAllQuintas();
	
	public QuintaResponse getQuinta(Long id) throws ResourceNotFoundExc;
	
	public QuintaResponse saveQuinta(QuintaDTO t, List<MultipartFile> files) throws IOException;
	
//	public void updateQuintaByID(Quinta quinta); // PATCH

	public QuintaResponse updateQuinta(QuintaResponse quinta, QuintaDTO quintaDTO, List<MultipartFile> files) throws ResourceNotFoundExc; // PUT

	public void deleteQuintaByID(Long id) throws ResourceNotFoundExc;
	
	public boolean existsQuintaByID(Long id);

}
