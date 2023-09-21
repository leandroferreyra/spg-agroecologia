package spg.agroecologia.tesina.enums;

import lombok.Getter;

public enum PosicionNombre {
	
	CONSUMIDOR("Consumidor/a"), 
	PRODUCTOR("Productor/a"),
	EQUIPO_TECNICO("Equipo técnico"),
	REPRESENTANTE_DE_ORGANIZACION("Reprensentante de organización");

	@Getter
	private String nombre;
	
	PosicionNombre(String nombre) {
		this.nombre = nombre;
	}

}
