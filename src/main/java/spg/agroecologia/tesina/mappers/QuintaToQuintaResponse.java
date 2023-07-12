package spg.agroecologia.tesina.mappers;


import java.sql.Blob;
import java.sql.SQLException;
import java.util.stream.Collectors;

import javax.sql.rowset.serial.SerialBlob;

import org.springframework.stereotype.Component;

import spg.agroecologia.tesina.dtos.responses.ImagenResponse;
import spg.agroecologia.tesina.dtos.responses.QuintaResponse;
import spg.agroecologia.tesina.entities.Quinta;


@Component
public class QuintaToQuintaResponse implements IMapper<Quinta, QuintaResponse> {

	@Override
	public QuintaResponse map(Quinta quinta) {
		
		return QuintaResponse.builder()
		.id(quinta.getId())
		.nombreQuinta(quinta.getNombreQuinta())
		.nombreProductor(quinta.getNombreProductor())
		.direccion(quinta.getDireccion())
		.selloGarantia(quinta.getSelloGarantia())
		.superficieTotalCampo(quinta.getSuperficieTotalCampo())
		.superficieTotalInvernaculo(quinta.getSuperficieTotalInvernaculo())
		.superficieAgroecologiaCampo(quinta.getSuperficieAgroecologiaCampo())
		.superficieAgroecologiaInvernaculo(quinta.getSuperficieAgroecologiaInvernaculo())
		.comentarios(quinta.getComentarios())
		.usuarioOperacion(quinta.getUsuarioOperacion())
		.fechaCreacion(quinta.getFechaCreacion())
		.fechaUltimaVisita(quinta.getFechaUltimaVisita())
		.imagenes(quinta.getImagenes() != null ? quinta.getImagenes().stream().map(imagen -> {
			try {
				return ImagenResponse.builder().id(imagen.getId()).tipo(imagen.getType()).contenido(convertirBytesABlob(imagen.getContenido())).build();
			} catch (SQLException e) {
				e.printStackTrace();
			}
			return null;
		}).collect(Collectors.toList()) : null)
		.build();
	}
	
	private Blob convertirBytesABlob(byte[] bytes) throws SQLException {
	    return new SerialBlob(bytes);
	}

}
