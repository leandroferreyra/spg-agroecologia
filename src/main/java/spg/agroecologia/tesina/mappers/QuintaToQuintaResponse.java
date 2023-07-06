package spg.agroecologia.tesina.mappers;


import org.springframework.stereotype.Component;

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
		.superficieTotalCampo(quinta.getSuperficieTotalCampo())
		.superficieTotalInvernaculo(quinta.getSuperficieTotalInvernaculo())
		.superficieAgroecologiaCampo(quinta.getSuperficieAgroecologiaCampo())
		.superficieAgroecologiaInvernaculo(quinta.getSuperficieAgroecologiaInvernaculo())
		.comentarios(quinta.getComentarios())
		.usuarioOperacion(quinta.getUsuarioOperacion())
		.fechaCreacion(quinta.getFechaCreacion())
		.build();
	}

}
