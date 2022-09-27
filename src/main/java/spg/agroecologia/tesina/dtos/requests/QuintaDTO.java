package spg.agroecologia.tesina.dtos.requests;

import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class QuintaDTO {
	
	private String nombreQuinta;
	private String direccionCompleta;
	private String nombreProductor;
	private Integer superficieTotalInvernaculo;
	private Integer superficieTotalCampo;
	private Integer superficieAgroecologiaInvernaculo;
	private Integer superficieAgroecologiaCampo;
	private String comentarios;
	private String usuarioOperacion;

}
