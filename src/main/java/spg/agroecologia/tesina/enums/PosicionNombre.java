package spg.agroecologia.tesina.enums;

import lombok.Getter;

public enum PosicionNombre {
	
	CONSUMIDOR("Consumidor"), 
	PRODUCTOR("Productor"),
	EQUIPO_TECNICO("Equipo técnico"),
	REPRESENTANTE_DE_ORGANIZACION("Reprensentante de organización");

	@Getter
	private String nombre;
	
	PosicionNombre(String nombre) {
		this.nombre = nombre;
	}

}
