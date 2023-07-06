package spg.agroecologia.tesina.dtos.requests;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class VisitaDTO {
	
	private Integer quintaId;
	
	private String usuarioOperacion;
	
	private OffsetDateTime fechaVisita;
	
    private List<VisitaParametroDTO> parametros;

    private String integrantes;

}
