package spg.agroecologia.tesina.mappers;

import java.sql.Blob;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javax.sql.rowset.serial.SerialBlob;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import spg.agroecologia.tesina.dtos.responses.ImagenResponse;
import spg.agroecologia.tesina.dtos.responses.UsuarioResponse;
import spg.agroecologia.tesina.dtos.responses.VisitaParametroResponse;
import spg.agroecologia.tesina.dtos.responses.VisitaResponse;
import spg.agroecologia.tesina.entities.Visita;
import spg.agroecologia.tesina.repositories.UsuarioRepository;

@Component
public class VisitaToVisitaResponse implements IMapper<Visita, VisitaResponse> {
	
	@Autowired
	private QuintaToQuintaResponse mapQuintaToQuintaResponse;
	
	@Autowired
	private ParametroToParametroResponse mapParametroToParametroResponse;

	@Override
	public VisitaResponse map(Visita in) {
		List<VisitaParametroResponse> visitasParametroResponse = (List<VisitaParametroResponse>) in.getParametros().stream()
        			.map(visitaParametro -> VisitaParametroResponse.builder()
	                   .id(visitaParametro.getId())
	                   .nombre(visitaParametro.getNombre())
	                   .aspiracionesFamiliares(visitaParametro.getAspiracionesFamiliares())
	                   .comentarios(visitaParametro.getComentarios())
	                   .sugerencias(visitaParametro.getSugerencias())
	                   .cumple(visitaParametro.isCumple())
	                   .parametro(this.mapParametroToParametroResponse.map(visitaParametro.getParametro()))
	                   .build())
        			.collect(Collectors.toList());
		
		VisitaResponse response = new VisitaResponse();
		response.setId(in.getId());
		response.setVisitaParametrosResponse(visitasParametroResponse);
		response.setFechaActualizacion(in.getFechaActualizacion());
		response.setFechaCreacion(in.getFechaCreacion());
		response.setFechaVisita(in.getFechaVisita());
		response.setUsuarioOperacion(in.getUsuarioOperacion());
		List<UsuarioResponse> usuarioResponse = in.getIntegrantes().stream()
				.map(usuario -> UsuarioResponse.builder().nombre(usuario.getNombre()).email(usuario.getEmail()).id(usuario.getId()).build()).collect(Collectors.toList());
		response.setIntegrantes(usuarioResponse);
		response.setQuintaResponse(this.mapQuintaToQuintaResponse.map(in.getQuinta()));
		response.setComentarioImagenes(in.getComentarioImagenes());
		
		if (in.getImagenes() == null) {
			response.setImagenes(null);
		} else {
			response.setImagenes(in.getImagenes().stream().map(imagen -> {
				try {
					return ImagenResponse.builder().id(imagen.getId()).tipo(imagen.getType()).contenido(convertirBytesABlob(imagen.getContenido())).build();
				} catch (SQLException e) {
					e.printStackTrace();
				}
				return null;
			}).collect(Collectors.toList()));
		}
		return response;
	}
	
	private Blob convertirBytesABlob(byte[] bytes) throws SQLException {
	    return new SerialBlob(bytes);
	}

}
