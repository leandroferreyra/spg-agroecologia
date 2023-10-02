package spg.agroecologia.tesina.services;


import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import spg.agroecologia.tesina.dtos.requests.HomeDTO;
import spg.agroecologia.tesina.dtos.responses.HomeResponse;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;

public interface HomeService {
	
	HomeResponse getHomeByID(Long id) throws ResourceNotFoundExc, BadRequestExc;
	
	public List<HomeResponse> getHome();
	
	public HomeResponse saveHome(HomeDTO home, List<MultipartFile> files) throws BadRequestExc;
	
	void deleteByID(Long id);
	

}
