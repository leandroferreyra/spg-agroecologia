package spg.agroecologia.tesina.dtos.requests;

import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import spg.agroecologia.tesina.entities.ImageModel;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class QuintaDTO {
	
	private String nombreQuinta;
	private String direccion;
	private String nombreProductor;
	private Integer superficieTotalInvernaculo;
	private Integer superficieTotalCampo;
	private Integer superficieAgroecologiaInvernaculo;
	private Integer superficieAgroecologiaCampo;
	private String comentarios;
	private String usuarioOperacion;
//	private Set<ImageModel> fotos;

}
