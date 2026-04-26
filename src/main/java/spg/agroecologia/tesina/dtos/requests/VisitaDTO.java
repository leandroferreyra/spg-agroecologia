package spg.agroecologia.tesina.dtos.requests;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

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
	
	@JsonFormat(pattern = "dd-MM-yyyy")
	private LocalDate fechaVisita;
	
    private List<VisitaParametroDTO> parametros;

    private List<Integer> integrantes;
    
    private String comentarios;
    
}


