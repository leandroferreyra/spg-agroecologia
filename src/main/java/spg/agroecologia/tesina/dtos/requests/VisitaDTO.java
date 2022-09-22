package spg.agroecologia.tesina.dtos.requests;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class VisitaDTO {
	
	private Long quintaID;
	// Mejorar la biodiversidad

	private Boolean rotacionBiodiversidad;
	private Boolean verdurasVariadas;
	private Boolean combinaciones;
	private Boolean barreras;
	private Boolean corredorBiologico;
	
	// Fortalecimiento de la nutrición, de la estructura y vida del suelo
	
	private Boolean coberturaVegetal;
	private Boolean abonoVerde;
	private Boolean incorporacionAbonos;
	private Boolean rotacionFortalecimiento;
	private Boolean observacionDirecta;

}
