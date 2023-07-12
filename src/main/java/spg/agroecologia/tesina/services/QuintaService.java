package spg.agroecologia.tesina.services;

import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import spg.agroecologia.tesina.dtos.requests.QuintaDTO;
import spg.agroecologia.tesina.dtos.responses.QuintaResponse;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;


public interface QuintaService {
	
		
	public List<QuintaResponse> getAllQuintas();
	
	public QuintaResponse getQuinta(Long id) throws ResourceNotFoundExc;
	
	public QuintaResponse saveQuinta(QuintaDTO t, List<MultipartFile> files) throws IOException;
	
	public QuintaResponse updateQuinta(QuintaResponse quinta, QuintaDTO quintaDTO, List<MultipartFile> files) throws ResourceNotFoundExc; // PUT

	public void deleteQuintaByID(Long id) throws ResourceNotFoundExc;
	
	public boolean existsQuintaByID(Long id);
	
	void modificarFechaUltimaVisita(Long idQuinta, OffsetDateTime fechaUltimaVisita);

}
