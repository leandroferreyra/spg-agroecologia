package spg.agroecologia.tesina.validations;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.dtos.requests.EstrategiaDTO;
import spg.agroecologia.tesina.exceptions.BadRequestExc;

@Slf4j
@Component
public class EstrategiaValidation {

	public void validateEstrategia(EstrategiaDTO estrategia) throws BadRequestExc {
		if (StringUtils.isBlank(estrategia.getNombre())) {
			log.error("El parámetro 'nombre' es obligatorio.");
			throw new BadRequestExc("El parámetro 'nombre' es obligatorio.");
		}
		if (StringUtils.isBlank(estrategia.getSituacionEsperable())) {
			log.error("El parámetro 'situacionEsperable' es obligatorio.");
			throw new BadRequestExc("El parámetro 'situacionEsperable' es obligatorio.");
		}
	}

}
