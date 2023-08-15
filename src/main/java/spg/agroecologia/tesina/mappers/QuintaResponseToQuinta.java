package spg.agroecologia.tesina.mappers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.google.common.util.concurrent.Service;

import spg.agroecologia.tesina.dtos.responses.QuintaResponse;
import spg.agroecologia.tesina.entities.ImagenQuinta;
import spg.agroecologia.tesina.entities.Quinta;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.repositories.ImagenQuintaRepository;
import spg.agroecologia.tesina.services.ImagenQuintaService;

@Component
public class QuintaResponseToQuinta implements IMapper<QuintaResponse, Quinta> {

	@Autowired
	private ImagenQuintaService imagenQuintaService;

	@Override
	public Quinta map(QuintaResponse in) {
		Quinta quinta = new Quinta();
		quinta.setId(in.getId());
		quinta.setComentarios(in.getComentarios());
		quinta.setDireccion(in.getDireccion());
		quinta.setNombreProductor(in.getNombreProductor());
		quinta.setOrganizacion(in.getOrganizacion());
		quinta.setSelloGarantia(in.getSelloGarantia());
		quinta.setSuperficieAgroecologiaCampo(in.getSuperficieAgroecologiaCampo());
		quinta.setSuperficieAgroecologiaInvernaculo(in.getSuperficieAgroecologiaInvernaculo());
		quinta.setSuperficieTotalCampo(in.getSuperficieTotalCampo());
		quinta.setSuperficieTotalInvernaculo(in.getSuperficieTotalInvernaculo());
		quinta.setUsuarioOperacion(in.getUsuarioOperacion());
		quinta.setFechaCreacion(in.getFechaCreacion());
		quinta.setFechaUltimaVisita(in.getFechaUltimaVisita());
		List<ImagenQuinta> imagenesQuinta = new ArrayList<>();
		if (in.getImagenes() != null) {
			in.getImagenes().stream().forEach(imagen -> {
				try {
					ImagenQuinta im = imagenQuintaService.getImagenById(imagen.getId());
					imagenesQuinta.add(im);
				} catch (ResourceNotFoundExc e) {
					e.printStackTrace();
				}
			});
		}
		quinta.setImagenes(imagenesQuinta);
		return quinta;
	}

}
