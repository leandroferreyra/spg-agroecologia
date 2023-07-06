package spg.agroecologia.tesina.mappers;


import org.springframework.stereotype.Component;

import spg.agroecologia.tesina.dtos.responses.QuintaResponse;
import spg.agroecologia.tesina.entities.Quinta;


@Component
public class QuintaResponseToQuinta implements IMapper<QuintaResponse, Quinta> {

	@Override
	public Quinta map(QuintaResponse in) {
		Quinta quinta= new Quinta();
		quinta.setId(in.getId());
		quinta.setComentarios(in.getComentarios());
		quinta.setDireccion(in.getDireccion());
		quinta.setNombreProductor(in.getNombreProductor());
		quinta.setNombreQuinta(in.getNombreQuinta());
		quinta.setSuperficieAgroecologiaCampo(in.getSuperficieAgroecologiaCampo());
		quinta.setSuperficieAgroecologiaInvernaculo(in.getSuperficieAgroecologiaInvernaculo());
		quinta.setSuperficieTotalCampo(in.getSuperficieTotalCampo());
		quinta.setSuperficieTotalInvernaculo(in.getSuperficieTotalInvernaculo());
		quinta.setUsuarioOperacion(in.getUsuarioOperacion());
		quinta.setFechaCreacion(in.getFechaCreacion());
		return quinta;
	}

}
