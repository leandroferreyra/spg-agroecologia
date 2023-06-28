package spg.agroecologia.tesina.dtos.requests;

import lombok.Getter;

@Getter
public enum ParametroEnum {
	
	
	// Mejorar la biodiversidad

	ROTACIONES_BIODIVERSIDAD("Rotaciones biodiversidad"),
	VERDURAS_VARIADAS_CAMPO("Verduras variadas campo"),
	VERDURAS_VARIADAS_INVERNACULO("Verduras variadas invernáculo"),
	COMBINACIONES("Combinaciones"),
	BARRERAS_CAMPO("Barreras campo"),
	BARRERAS_INVERNACULO("Barreras invernáculo"),
	CORREDOR_BIOLOGICO_CAMPO("Corredor biológico campo"),
	CORREDOR_BIOLOGICO_INVERNACULO("Corredor biológico invernáculo"),

	// Fortalecimiento de la nutrición, de la estructura y vida del suelo

	COBERTURA_VEGETAL("Cobertura vegetal"),
	ABONO_VERDE("Abono verde"),
	INCORPORACION_ABONOS("Incorporación abonos"),
	ROTACIONES_FORTALECIMIENTO("Rotaciones fortalecimiento"),
	OBSERVACION_DIRECTA("Observación directa");
	
	private String nombre;
	
	private ParametroEnum(String nombre) {
		this.nombre= nombre;
	}

}
