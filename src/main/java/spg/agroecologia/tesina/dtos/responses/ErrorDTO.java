package spg.agroecologia.tesina.dtos.responses;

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
public class ErrorDTO {
	
	private int codigoError;
	private String detalleError;
	private String descripcion;

}
