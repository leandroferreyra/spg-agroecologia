package spg.agroecologia.tesina.mappers;


import java.time.OffsetDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import spg.agroecologia.tesina.dtos.requests.UsuarioDTO;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.enums.RolNombre;
import spg.agroecologia.tesina.services.RolService;


@Component
public class UsuarioDTOtoUsuario implements IMapper<UsuarioDTO, Usuario>{

//	private final static String ESTADO_DESAHABILITADO = "0";
	
	@Autowired
	RolService rolService;
	
	@Override
	public Usuario map(UsuarioDTO in) {
		Usuario usuario = new Usuario();
		usuario.setEmail(in.getEmail());
		usuario.setNombre(in.getNombre());
		usuario.setPassword(in.getPassword());
//		usuario.setEstado(ESTADO_DESAHABILITADO);
		usuario.setOrganizacion(in.getOrganizacion());
		usuario.setFechaCreacion(OffsetDateTime.now());
		usuario.getRoles().add(rolService.getRolByNombre(RolNombre.ROLE_USER).get());
		if (in.getRoles().contains("admin")) {
			usuario.getRoles().add(rolService.getRolByNombre(RolNombre.ROLE_ADMIN).get());
		} 
		return usuario;
	}

}
