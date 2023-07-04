package spg.agroecologia.tesina.dtos.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PosicionResponse {
	
	private Long id;
	private String nombre;
	public Boolean habilitado;

}
