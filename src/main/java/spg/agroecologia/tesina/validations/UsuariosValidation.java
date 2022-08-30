package spg.agroecologia.tesina.validations;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.dtos.UsuarioDTO;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.exceptions.BadRequestExc;

@Slf4j
@Component
public class UsuariosValidation {
	
//	private static final log log = logFactory.getlog(UsuariosValidation.class);
	
//	public void validateParam(String param, Object paramType) throws BadRequestExc {
//		if (StringUtils.isBlank((CharSequence) paramType)) {
//			log.error("El parámetro "+param+" es obligatorio.");
//			throw new BadRequestExc("El parámetro "+param+" es obligatorio.");
//		}
//	}
	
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
	}
	
	public void validateID(Long id) throws BadRequestExc {
		if (id == null) {
			log.error("El parámetro 'Mail' es obligatorio.");
			throw new BadRequestExc("El parámetro 'Mail' es obligatorio.");
		}
	}

}
