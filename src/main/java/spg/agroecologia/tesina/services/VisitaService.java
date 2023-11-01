package spg.agroecologia.tesina.services;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import spg.agroecologia.tesina.dtos.requests.VisitaDTO;
import spg.agroecologia.tesina.dtos.responses.VisitaResponse;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.entities.Visita;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;


public interface VisitaService {
	
	public List<VisitaResponse> getVisitas();
	
	public VisitaResponse getVisita(Long id) throws ResourceNotFoundExc;
	
	public Visita get(Long id) throws ResourceNotFoundExc;
	
	public VisitaResponse save(VisitaDTO visitaDTO, List<MultipartFile> files) throws ResourceNotFoundExc;
	
	public void deleteVisitaByID(Long id) throws ResourceNotFoundExc;
	
	public VisitaResponse cerrarVisita(Long id) throws ResourceNotFoundExc, BadRequestExc;

	public List<VisitaResponse> getByQuintaID(Long quintaId) throws ResourceNotFoundExc;
	
	public VisitaResponse updateVisita(Visita visita, VisitaDTO visitaDTO, List<MultipartFile> files) throws BadRequestExc;
	
}
