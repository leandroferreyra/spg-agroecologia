package spg.agroecologia.tesina.dtos.requests;


import org.springframework.web.multipart.MultipartFile;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
	
@Data
@NoArgsConstructor
@AllArgsConstructor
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
 
}
