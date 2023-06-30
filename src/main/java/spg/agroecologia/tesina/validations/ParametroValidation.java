package spg.agroecologia.tesina.validations;

import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.exceptions.BadRequestExc;

@Slf4j
@Component
public class ParametroValidation {
	
	
	public void validateID(Long id) throws BadRequestExc {
		if (id == null) {
			log.error("El parámetro 'ID' es obligatorio.");
			throw new BadRequestExc("El parámetro 'ID' es obligatorio.");
		}
	}

}
