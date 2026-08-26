package spg.agroecologia.tesina.validations;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

import spg.agroecologia.tesina.exceptions.BadRequestExc;

class ParametroValidationTest {

	private final ParametroValidation validation = new ParametroValidation();

	@Test
	void lanzaExcepcionSiIdEsNull() {
		assertThatThrownBy(() -> validation.validateID(null))
				.isInstanceOf(BadRequestExc.class)
				.hasMessageContaining("ID");
	}

	@Test
	void noLanzaExcepcionSiIdEsValido() {
		assertThatCode(() -> validation.validateID(1L)).doesNotThrowAnyException();
	}

}
