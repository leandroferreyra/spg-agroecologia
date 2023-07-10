package spg.agroecologia.tesina.dtos.responses;


import java.sql.Blob;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ImagenResponse {
	
	private Long id;
	private Blob contenido;
	private String tipo;

}
