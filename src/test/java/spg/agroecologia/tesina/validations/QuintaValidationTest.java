package spg.agroecologia.tesina.validations;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

import spg.agroecologia.tesina.dtos.requests.QuintaDTO;
import spg.agroecologia.tesina.exceptions.BadRequestExc;

class QuintaValidationTest {

	private final QuintaValidation validation = new QuintaValidation();

	private QuintaDTO quintaValida() {
		QuintaDTO dto = new QuintaDTO();
		dto.setOrganizacion("Org");
		dto.setNombreProductor("Productor");
		dto.setDireccion("Calle 123");
		dto.setSuperficieTotalCampo(100D);
		dto.setSuperficieTotalInvernaculo(50D);
		dto.setSuperficieAgroecologiaCampo(10D);
		dto.setSuperficieAgroecologiaInvernaculo(5D);
		return dto;
	}

	@Test
	void lanzaExcepcionSiOrganizacionEsBlank() {
		QuintaDTO dto = quintaValida();
		dto.setOrganizacion(" ");

		assertThatThrownBy(() -> validation.validateQuinta(dto))
				.isInstanceOf(BadRequestExc.class)
				.hasMessageContaining("Organización");
	}

	@Test
	void lanzaExcepcionSiNombreProductorEsBlank() {
		QuintaDTO dto = quintaValida();
		dto.setNombreProductor(" ");

		assertThatThrownBy(() -> validation.validateQuinta(dto))
				.isInstanceOf(BadRequestExc.class)
				.hasMessageContaining("NombreProductor");
	}

	@Test
	void lanzaExcepcionSiDireccionEsBlank() {
		QuintaDTO dto = quintaValida();
		dto.setDireccion(" ");

		assertThatThrownBy(() -> validation.validateQuinta(dto))
				.isInstanceOf(BadRequestExc.class)
				.hasMessageContaining("Direccion");
	}

	@Test
	void lanzaExcepcionSiSuperficieAgroecologiaCampoEsNull() {
		QuintaDTO dto = quintaValida();
		dto.setSuperficieAgroecologiaCampo(null);

		assertThatThrownBy(() -> validation.validateQuinta(dto))
				.isInstanceOf(BadRequestExc.class)
				.hasMessageContaining("SuperficieAgroecologiaCampo");
	}

	@Test
	void lanzaExcepcionSiSuperficieAgroecologiaInvernaculoEsNull() {
		QuintaDTO dto = quintaValida();
		dto.setSuperficieAgroecologiaInvernaculo(null);

		assertThatThrownBy(() -> validation.validateQuinta(dto))
				.isInstanceOf(BadRequestExc.class)
				.hasMessageContaining("SuperficieAgroecologiaInvernaculo");
	}

	@Test
	void lanzaExcepcionSiSuperficieTotalCampoEsNull() {
		QuintaDTO dto = quintaValida();
		dto.setSuperficieTotalCampo(null);

		assertThatThrownBy(() -> validation.validateQuinta(dto))
				.isInstanceOf(BadRequestExc.class)
				.hasMessageContaining("SuperficieTotalCampo");
	}

	@Test
	void lanzaExcepcionSiSuperficieTotalInvernaculoEsNull() {
		QuintaDTO dto = quintaValida();
		dto.setSuperficieTotalInvernaculo(null);

		assertThatThrownBy(() -> validation.validateQuinta(dto))
				.isInstanceOf(BadRequestExc.class)
				.hasMessageContaining("SuperficieTotalInvernaculo");
	}

	@Test
	void lanzaExcepcionSiSuperficieAgroecologiaCampoSuperaElTotal() {
		QuintaDTO dto = quintaValida();
		dto.setSuperficieAgroecologiaCampo(200D); // supera el total de campo (100)

		assertThatThrownBy(() -> validation.validateQuinta(dto))
				.isInstanceOf(BadRequestExc.class)
				.hasMessageContaining("SuperficieAgroecologiaCampo");
	}

	@Test
	void lanzaExcepcionSiSuperficieAgroecologiaInvernaculoSuperaElTotalDeCampo() {
		// La segunda validación compara agroInvernaculo contra totalCampo (no contra
		// totalInvernaculo salvo en el segundo operando, igual al primer bloque).
		// Para activar SOLO este segundo bloque: agroCampo <= totalCampo,
		// agroInvernaculo <= totalInvernaculo, pero agroInvernaculo > totalCampo.
		QuintaDTO dto = quintaValida();
		dto.setSuperficieTotalCampo(10D);
		dto.setSuperficieTotalInvernaculo(100D);
		dto.setSuperficieAgroecologiaCampo(5D);
		dto.setSuperficieAgroecologiaInvernaculo(50D);

		assertThatThrownBy(() -> validation.validateQuinta(dto))
				.isInstanceOf(BadRequestExc.class)
				.hasMessageContaining("SuperficieAgroecologiaInvernaculo");
	}

	@Test
	void noLanzaExcepcionSiQuintaEsValida() {
		QuintaDTO dto = quintaValida();

		assertThatCode(() -> validation.validateQuinta(dto)).doesNotThrowAnyException();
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
