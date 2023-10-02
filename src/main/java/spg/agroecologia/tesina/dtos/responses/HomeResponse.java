package spg.agroecologia.tesina.dtos.responses;


import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HomeResponse {

	private Long id;
	private String titulo;
	private String contenido;
	private List<ImagenResponse> imagenes;

	
}
