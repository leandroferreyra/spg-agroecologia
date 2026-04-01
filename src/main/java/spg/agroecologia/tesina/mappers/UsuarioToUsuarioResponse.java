package spg.agroecologia.tesina.mappers;


import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import spg.agroecologia.tesina.dtos.responses.PosicionResponse;
import spg.agroecologia.tesina.dtos.responses.UsuarioResponse;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.enums.RolNombre;

@Component
public class UsuarioToUsuarioResponse implements Converter<Usuario, UsuarioResponse>{

	@Override
	public UsuarioResponse convert(Usuario source) {
		return UsuarioResponse.builder()
				.id(source.getId())
				.nombre(source.getNombre())
				.organizacion(source.getOrganizacion())
				.email(source.getEmail())
				.celular(source.getCelular())
				.estado(source.getEstado())
				.posicionResponse(PosicionResponse.builder().id(source.getPosicion().getId()).nombre(source.getPosicion().getNombre()).habilitado(source.getPosicion().getHabilitado()).build())
				.roles(source.getRoles())
				.isAdmin(source.getRoles().stream().anyMatch(rol -> rol.getNombre().equals(RolNombre.ROLE_ADMIN)))
				.build();
	}

}
