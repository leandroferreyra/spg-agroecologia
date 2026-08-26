package spg.agroecologia.tesina.validations;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

import spg.agroecologia.tesina.dtos.requests.LoginDTO;
import spg.agroecologia.tesina.exceptions.BadRequestExc;

class LoginValidationTest {

	private final LoginValidation validation = new LoginValidation();

	@Test
	void lanzaExcepcionSiEmailEsBlank() {
		LoginDTO login = new LoginDTO();
		login.setEmail(" ");
		login.setPassword("123456");

		assertThatThrownBy(() -> validation.validateLogin(login))
				.isInstanceOf(BadRequestExc.class)
				.hasMessageContaining("Mail");
	}

	@Test
	void lanzaExcepcionSiEmailEsNull() {
		LoginDTO login = new LoginDTO();
		login.setPassword("123456");

		assertThatThrownBy(() -> validation.validateLogin(login))
				.isInstanceOf(BadRequestExc.class)
				.hasMessageContaining("Mail");
	}

	@Test
	void lanzaExcepcionSiPasswordEsBlank() {
		LoginDTO login = new LoginDTO();
		login.setEmail("test@test.com");
		login.setPassword("");

		assertThatThrownBy(() -> validation.validateLogin(login))
				.isInstanceOf(BadRequestExc.class)
				.hasMessageContaining("Password");
	}

	@Test
	void noLanzaExcepcionSiEmailYPasswordSonValidos() {
		LoginDTO login = new LoginDTO();
		login.setEmail("test@test.com");
		login.setPassword("123456");

		assertThatCode(() -> validation.validateLogin(login)).doesNotThrowAnyException();
	}

}
