package spg.agroecologia.tesina.services;

import java.util.List;

import spg.agroecologia.tesina.dtos.requests.PosicionDTO;
import spg.agroecologia.tesina.dtos.responses.PosicionResponse;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;

public interface PosicionService {
	
	public List<PosicionResponse> getPosiciones();
	
	public PosicionResponse getPosicion(Integer id) throws ResourceNotFoundExc;
	
	public PosicionResponse save(PosicionDTO posicionDTO) throws BadRequestExc;
	
	public void updateStatus(Long id) throws BadRequestExc, ResourceNotFoundExc;
	
	public void updateNombre(Long id, PosicionDTO posicionDTO) throws BadRequestExc, ResourceNotFoundExc;



}
