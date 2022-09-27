package spg.agroecologia.tesina.mappers;


import java.time.OffsetDateTime;

import org.springframework.stereotype.Component;

import spg.agroecologia.tesina.dtos.requests.UsuarioDTO;
import spg.agroecologia.tesina.entities.Usuario;


@Component
public class UsuarioDTOtoUsuario implements IMapper<UsuarioDTO, Usuario>{

	private final static String ESTADO_DESAHABILITADO = "0";
	
	@Override
	public Usuario map(UsuarioDTO in) {
		Usuario usuario = new Usuario();
		usuario.setEmail(in.getEmail());
		usuario.setNombre(in.getNombre());
		usuario.setPassword(in.getPassword());
		usuario.setEstado(ESTADO_DESAHABILITADO);
		usuario.setOrganizacion(in.getOrganizacion());
		usuario.setFechaCreacion(OffsetDateTime.now());
		return usuario;
	}

}
