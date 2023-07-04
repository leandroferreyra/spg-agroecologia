package spg.agroecologia.tesina.dtos.requests;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VisitaParametroDTO {
    
	private Integer parametroId;
    private boolean cumple;
    private String sugerencias;
    private String comentarios;
    private String aspiracionesFamiliares;

}