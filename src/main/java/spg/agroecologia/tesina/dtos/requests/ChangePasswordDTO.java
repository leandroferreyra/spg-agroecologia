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
public class ChangePasswordDTO {
	
	private String claveAnterior;
	private String claveNueva;
	
}
