package spg.agroecologia.tesina.dtos.requests;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
	
@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuintaDTO {
	
	private String organizacion;
	private String direccion;
	private String nombreProductor;
	private String selloGarantia;
	private Double superficieTotalInvernaculo;
	private Double superficieTotalCampo;
	private Double superficieAgroecologiaInvernaculo;
	private Double superficieAgroecologiaCampo;
	private String comentarios;
	private String usuarioOperacion;
 
}
