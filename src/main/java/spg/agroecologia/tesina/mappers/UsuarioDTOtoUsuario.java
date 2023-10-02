package spg.agroecologia.tesina.mappers;


import java.time.OffsetDateTime;

import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import spg.agroecologia.tesina.dtos.requests.UsuarioDTO;
import spg.agroecologia.tesina.dtos.responses.PosicionResponse;
import spg.agroecologia.tesina.entities.Posicion;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.enums.RolNombre;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.services.PosicionService;
import spg.agroecologia.tesina.services.RolService;


@Component
@RequiredArgsConstructor
public class UsuarioDTOtoUsuario implements IMapper<UsuarioDTO, Usuario>{

	private final RolService rolService;
	
	private final PosicionService posicionService;
	
	@Override
	public Usuario map(UsuarioDTO in) throws ResourceNotFoundExc {
		Usuario usuario = new Usuario();
		usuario.setEmail(in.getEmail());
		usuario.setNombre(in.getNombre());
		usuario.setPassword(in.getPassword());
		usuario.setEstado(Boolean.FALSE);
		usuario.setCelular(in.getCelular());
		usuario.setOrganizacion(in.getOrganizacion());
		usuario.setFechaCreacion(OffsetDateTime.now());
		PosicionResponse response = posicionService.getPosicion(in.getPosicion());
		Posicion posicion = new Posicion();
		posicion.setId(response.getId());
		posicion.setNombre(response.getNombre());
		usuario.setPosicion(posicion);
		usuario.setFechaActualizacion(OffsetDateTime.now());
		usuario.getRoles().add(rolService.getRolByNombre(RolNombre.ROLE_USER).get());
		if (in.getRoles().contains("admin")) {
			usuario.getRoles().add(rolService.getRolByNombre(RolNombre.ROLE_ADMIN).get());
		} 
		return usuario;
	}

}
