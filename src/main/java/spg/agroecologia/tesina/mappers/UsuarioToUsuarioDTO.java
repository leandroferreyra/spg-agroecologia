//package spg.agroecologia.tesina.mappers;
//
//
//import org.springframework.stereotype.Component;
//
//import spg.agroecologia.tesina.dtos.UsuarioDTO;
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
//		UsuarioDTO usuarioDTO = new UsuarioDTO();
//		usuarioDTO.setEmail(in.getEmail());
//		usuarioDTO.setNombre(in.getNombre());
//		usuarioDTO.setPassword(in.getPassword());
//		usuarioDTO.setEstado(in.getEstado());
//		return usuarioDTO;
//	}
//
//}
