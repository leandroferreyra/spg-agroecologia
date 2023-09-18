package spg.agroecologia.tesina.validations;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.dtos.requests.UsuarioDTO;
import spg.agroecologia.tesina.exceptions.BadRequestExc;

@Slf4j
@Component
public class UsuariosValidation {
	
	public void validateUser(UsuarioDTO u) throws BadRequestExc {
		if (StringUtils.isBlank(u.getEmail())) {
			log.error("El parámetro 'Mail' es obligatorio.");
			throw new BadRequestExc("El parámetro 'Mail' es obligatorio.");
		}
		if (StringUtils.isBlank(u.getPassword())) {
			log.error("El parámetro 'Password' es obligatorio.");
			throw new BadRequestExc("El parámetro 'Password' es obligatorio.");
		}
		if (StringUtils.isBlank(u.getNombre())) {
			log.error("El parámetro 'Nombre' es obligatorio.");
			throw new BadRequestExc("El parámetro 'Nombre' es obligatorio.");
		}
		if (StringUtils.isBlank(u.getCelular())) {
			throw new BadRequestExc("El parámetro 'Celular' es obligatorio.");
		}
	}
	
	public void validateID(Long id) throws BadRequestExc {
		if (id == null) {
			log.error("El parámetro 'ID' es obligatorio.");
			throw new BadRequestExc("El parámetro 'ID' es obligatorio.");
		}
	}

}
