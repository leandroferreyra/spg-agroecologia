package spg.agroecologia.tesina.dtos.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ParametroResponse {

	public Long id;
	public String nombre;
	public String situacionEsperable;
	public PrincipioAgroecologicoResponse principioAgroecologico;
	public Boolean habilitado;
	
}
