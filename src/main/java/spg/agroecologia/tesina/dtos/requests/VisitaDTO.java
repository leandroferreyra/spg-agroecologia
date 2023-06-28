package spg.agroecologia.tesina.dtos.requests;

import java.util.List;
import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class VisitaDTO {
	
	private Long quintaId;
	
	private String usuarioOperacion;
	
//	private List<VisitaParametroDTO> parametros;
    private Map<String, VisitaParametroDTO> parametros;

	
	// Mejorar la biodiversidad

//	private Boolean rotacionBiodiversidad;
//	private String comentariosRotacionBiodiversidad;
//	private String aspiracionRotacionBiodiversidad;
//	private String sugerenciaRotacionBiodiversidad;
//	
//	private Boolean verdurasVariadasCampo;
//	private String comentariosVerdurasVariadasCampo;
//	private String aspiracionVerdurasVariadasCampo;
//	private String sugerenciaVerdurasVariadasCampo;
//	
//	private Boolean verdurasVariadasInvernaculo;
//	private String comentariosVerdurasVariadasInvernaculo;
//	private String aspiracionVerdurasVariadasInvernaculo;
//	private String sugerenciaVerdurasVariadasInvernaculo;
//	
//	private Boolean combinaciones;
//	private String comentariosCombinaciones;
//	private String aspiracionCombinaciones;
//	private String sugerenciaCombinaciones;
//	
//	private Boolean barrerasCampo;
//	private String comentariosBarrerasCampo;
//	private String aspiracionBarrerasCampo;
//	private String sugerenciaBarrerasCampo;
//	
//	private Boolean barrerasInvernaculo;
//	private String comentariosBarrerasInvernaculo;
//	private String aspiracionBarrerasInvernaculo;
//	private String sugerenciaBarrerasInvernaculo;
//	
//	private Boolean corredorBiologicoCampo;
//	private String comentariosCorredorBiologicoCampo;
//	private String aspiracionCorredorBiologicoCampo;
//	private String sugerenciaCorredorBiologicoCampo;
//	
//	private Boolean corredorBiologicoInvernaculo;
//	private String comentariosCorredorBiologicoInvernaculo;
//	private String aspiracionCorredorBiologicoInvernaculo;
//	private String sugerenciaCorredorBiologicoInvernaculo;
//	
	// Fortalecimiento de la nutrición, de la estructura y vida del suelo
	
//	private Boolean coberturaVegetal;
//	private String comentariosCoberturaVegetal;
//	private String aspiracionCoberturaVegetal;
//	private String sugerenciaCoberturaVegetal;
//	
//	private Boolean abonoVerde;
//	private String comentariosAbonoVerde;
//	private String aspiracionAbonoVerde;
//	private String sugerenciaAbonoVerde;
//	
//	private Boolean incorporacionAbonos;
//	private String comentariosIncorporacionAbonos;
//	private String aspiracionIncorporacionAbonos;
//	private String sugerenciaIncorporacionAbonos;
//	
//	private Boolean rotacionFortalecimiento;
//	private String comentariosRotacionFortalecimiento;
//	private String aspiracionRotacionFortalecimiento;
//	private String sugerenciaRotacionFortalecimiento;
//
//	private Boolean observacionDirecta;
//	private String comentariosObservacionDirecta;
//	private String aspiracionObservacionDirecta;
//	private String sugerenciaObservacionDirecta;

}
