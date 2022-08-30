package spg.agroecologia.tesina.services;

import spg.agroecologia.tesina.dtos.LoginDTO;
import spg.agroecologia.tesina.exceptions.BadRequestExc;

public interface LoginService {
	
	Boolean login(LoginDTO login) throws BadRequestExc;

}
