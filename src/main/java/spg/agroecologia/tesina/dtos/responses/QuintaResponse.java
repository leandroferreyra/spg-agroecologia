package spg.agroecologia.tesina.dtos.responses;

import java.time.OffsetDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuintaResponse {

	private Long id;
	private String nombreQuinta;
	private String direccion;
	private String nombreProductor;
	private String selloGarantia;
	private Integer superficieTotalInvernaculo;
	private Integer superficieTotalCampo;
	private Integer superficieAgroecologiaInvernaculo;
	private Integer superficieAgroecologiaCampo;
	private String comentarios;
	private String usuarioOperacion;
	private OffsetDateTime fechaCreacion;
	private OffsetDateTime fechaUltimaVisita;
	private List<ImagenResponse> imagenes;
	
}
