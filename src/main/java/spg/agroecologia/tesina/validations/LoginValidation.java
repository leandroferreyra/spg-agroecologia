package spg.agroecologia.tesina.validations;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.dtos.requests.LoginDTO;
import spg.agroecologia.tesina.dtos.requests.UsuarioDTO;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.exceptions.BadRequestExc;

@Slf4j
@Component
public class LoginValidation {
	
	
	public void validateLogin(LoginDTO login) throws BadRequestExc {
		if (StringUtils.isBlank(login.getEmail())) {
			log.error("El parámetro 'Mail' es obligatorio.");
			throw new BadRequestExc("El parámetro 'Mail' es obligatorio.");	
		}
		if (StringUtils.isBlank(login.getPassword())) {
			log.error("El parámetro 'Password' es obligatorio.");
			throw new BadRequestExc("El parámetro 'Password' es obligatorio.");
		}
	
	}

}
