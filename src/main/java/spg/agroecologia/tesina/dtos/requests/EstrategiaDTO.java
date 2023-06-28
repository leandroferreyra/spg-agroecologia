package spg.agroecologia.tesina.dtos.requests;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class EstrategiaDTO {
	
	private String nombre;
	private String situacionEsperable;

}
