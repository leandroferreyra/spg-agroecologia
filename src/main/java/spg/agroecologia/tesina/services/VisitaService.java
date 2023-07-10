package spg.agroecologia.tesina.services;

import java.util.List;
import java.util.Optional;

import org.springframework.web.multipart.MultipartFile;

import spg.agroecologia.tesina.dtos.requests.QuintaDTO;
import spg.agroecologia.tesina.dtos.requests.VisitaDTO;
import spg.agroecologia.tesina.dtos.responses.QuintaResponse;
import spg.agroecologia.tesina.dtos.responses.VisitaResponse;
import spg.agroecologia.tesina.entities.Quinta;
import spg.agroecologia.tesina.entities.Visita;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;


public interface VisitaService {
	
	
	public VisitaResponse getVisita(Long id) throws ResourceNotFoundExc;
	
	public VisitaResponse save(VisitaDTO visitaDTO, List<MultipartFile> files) throws ResourceNotFoundExc;
	
	public void deleteVisitaByID(Long id) throws ResourceNotFoundExc;

	public List<VisitaResponse> getByQuintaID(Long quintaId) throws ResourceNotFoundExc;
	
	public VisitaResponse updateVisita(VisitaResponse visitaResponse, VisitaDTO visitaDTO, List<MultipartFile> files);
	
}
