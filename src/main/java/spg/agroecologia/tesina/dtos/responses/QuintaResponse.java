package spg.agroecologia.tesina.dtos.responses;

import java.time.LocalDate;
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
	private String organizacion;
	private String direccion;
	private String nombreProductor;
	private String selloGarantia;
	private Double superficieTotalInvernaculo;
	private Double superficieTotalCampo;
	private Double superficieAgroecologiaInvernaculo;
	private Double superficieAgroecologiaCampo;
	private String comentarios;
	private String usuarioOperacion;
	private LocalDate fechaCreacion;
	private LocalDate fechaUltimaVisita;
	private List<ImagenResponse> imagenes;
	
}
