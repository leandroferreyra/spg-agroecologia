package spg.agroecologia.tesina.dtos.responses;

import java.time.OffsetDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import spg.agroecologia.tesina.enums.EstadoVisita;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VisitaResponse {

	private Long id;
	private OffsetDateTime fechaActualizacion;
	private OffsetDateTime fechaCreacion;
	private OffsetDateTime fechaVisita;
	private QuintaResponse quintaResponse;
	private String usuarioOperacion;
	private List<UsuarioResponse> integrantes;
	private List<VisitaParametroResponse> visitaParametrosResponse;
	private List<ImagenResponse> imagenes;
	private String comentarioImagenes;
	private String estadoVisita;
	
}
