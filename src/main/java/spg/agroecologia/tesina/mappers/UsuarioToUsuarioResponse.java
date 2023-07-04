package spg.agroecologia.tesina.mappers;


import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import spg.agroecologia.tesina.dtos.responses.UsuarioResponse;
import spg.agroecologia.tesina.entities.Usuario;

@Component
public class UsuarioToUsuarioResponse implements Converter<Usuario, UsuarioResponse>{

	@Override
	public UsuarioResponse convert(Usuario source) {
		return UsuarioResponse.builder()
				.id(source.getId())
				.nombre(source.getNombre())
				.organizacion(source.getOrganizacion())
				.email(source.getEmail())
//				.estado(source.getEstado())
				.roles(source.getRoles())
				.build();
	}

}
