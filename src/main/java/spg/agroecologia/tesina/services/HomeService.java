package spg.agroecologia.tesina.services;


import spg.agroecologia.tesina.dtos.requests.HomeDTO;
import spg.agroecologia.tesina.entities.Home;

public interface HomeService {
	
	public Home getHome();
	
	public Home saveHome(HomeDTO home);
	

}
