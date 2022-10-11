//package spg.agroecologia.tesina.mappers;
//
//
//import org.springframework.stereotype.Component;
//
//import spg.agroecologia.tesina.dtos.requests.UsuarioDTO;
//import spg.agroecologia.tesina.entities.Usuario;
//
//
//@Component
//public class UsuarioToUsuarioDTO implements IMapper<Usuario, UsuarioDTO>{
//
//	private final static String ESTADO_DESAHABILITADO = "0";
//	
//	@Override
//	public UsuarioDTO map(Usuario in) {
//		return UsuarioDTO.builder()
//				.nombre(in.getNombre())
//				.email(in.getEmail())
//				.organizacion(in.getOrganizacion())
//				.password(in.getPassword())
//				.roles(null)
//		UsuarioDTO usuarioDTO = new UsuarioDTO();
//		usuarioDTO.setEmail(in.getEmail());
//		usuarioDTO.setNombre(in.getNombre());
//		usuarioDTO.setPassword(in.getPassword());
//		usuarioDTO.setEstado(in.getEstado());
//		return usuarioDTO;
//	}
//
//}
