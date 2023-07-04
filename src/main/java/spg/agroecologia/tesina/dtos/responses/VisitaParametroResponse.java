package spg.agroecologia.tesina.dtos.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VisitaParametroResponse {

	private Long id;
	private ParametroResponse parametro;
	private String nombre;
	private boolean cumple;
	private String comentarios;
	private String aspiracionesFamiliares;
	private String sugerencias;

}
