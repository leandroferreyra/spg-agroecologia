package spg.agroecologia.tesina.validations;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

import spg.agroecologia.tesina.dtos.requests.UsuarioDTO;
import spg.agroecologia.tesina.exceptions.BadRequestExc;

class UsuariosValidationTest {

	private final UsuariosValidation validation = new UsuariosValidation();

	private UsuarioDTO.UsuarioDTOBuilder usuarioValido() {
		return UsuarioDTO.builder()
				.email("test@test.com")
				.password("123456")
				.nombre("Juan")
				.celular("11111111");
	}

	@Test
	void lanzaExcepcionSiEmailEsBlank() {
		UsuarioDTO u = usuarioValido().email(" ").build();

		assertThatThrownBy(() -> validation.validateUser(u))
				.isInstanceOf(BadRequestExc.class)
				.hasMessageContaining("Mail");
	}

	@Test
	void lanzaExcepcionSiPasswordEsBlank() {
		UsuarioDTO u = usuarioValido().password(" ").build();

		assertThatThrownBy(() -> validation.validateUser(u))
				.isInstanceOf(BadRequestExc.class)
				.hasMessageContaining("Password");
	}

	@Test
	void lanzaExcepcionSiNombreEsBlank() {
		UsuarioDTO u = usuarioValido().nombre(" ").build();

		assertThatThrownBy(() -> validation.validateUser(u))
				.isInstanceOf(BadRequestExc.class)
				.hasMessageContaining("Nombre");
	}

	@Test
	void lanzaExcepcionSiCelularEsBlank() {
		UsuarioDTO u = usuarioValido().celular(" ").build();

		assertThatThrownBy(() -> validation.validateUser(u))
				.isInstanceOf(BadRequestExc.class)
				.hasMessageContaining("Celular");
	}

	@Test
	void noLanzaExcepcionSiUsuarioEsValido() {
		UsuarioDTO u = usuarioValido().build();

		assertThatCode(() -> validation.validateUser(u)).doesNotThrowAnyException();
	}

	@Test
	void validateID_lanzaExcepcionSiIdEsNull() {
		assertThatThrownBy(() -> validation.validateID(null))
				.isInstanceOf(BadRequestExc.class)
				.hasMessageContaining("ID");
	}

	@Test
	void validateID_noLanzaExcepcionSiIdEsValido() {
		assertThatCode(() -> validation.validateID(1L)).doesNotThrowAnyException();
	}

}
