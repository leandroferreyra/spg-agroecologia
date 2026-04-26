package spg.agroecologia.tesina.mappers;

import java.time.LocalDate;
import java.time.OffsetDateTime;

import org.springframework.stereotype.Component;

import spg.agroecologia.tesina.dtos.requests.QuintaDTO;
import spg.agroecologia.tesina.entities.Quinta;


@Component
public class QuintaDTOToQuinta implements IMapper<QuintaDTO, Quinta> {

	@Override
	public Quinta map(QuintaDTO in) {
		Quinta quinta = new Quinta();
		quinta.setOrganizacion(in.getOrganizacion());
		quinta.setNombreProductor(in.getNombreProductor());
		quinta.setDireccion(in.getDireccion());
		quinta.setSelloGarantia(in.getSelloGarantia());
		quinta.setComentarios(in.getComentarios());
		quinta.setSuperficieAgroecologiaCampo(in.getSuperficieAgroecologiaCampo());
		quinta.setSuperficieAgroecologiaInvernaculo(in.getSuperficieAgroecologiaInvernaculo());
		quinta.setSuperficieTotalCampo(in.getSuperficieTotalCampo());
		quinta.setSuperficieTotalInvernaculo(in.getSuperficieTotalInvernaculo());
		quinta.setFechaCreacion(LocalDate.now());
		quinta.setFechaActualizacion(LocalDate.now());
		quinta.setUsuarioOperacion(in.getUsuarioOperacion());
		return quinta;
	}

}
