package spg.agroecologia.tesina.servicesImpl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.security.model.UsuarioPrincipal;
import spg.agroecologia.tesina.services.UsuarioService;

@Service
public class UserDetailServiceImpl implements UserDetailsService{
	
	@Autowired
	UsuarioService usuarioService;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Optional<Usuario> usuario = usuarioService.getUsuarioByEmail(username);
		if (!usuario.isPresent()) {
			throw new UsernameNotFoundException("Usuario no existe");
		}
		return UsuarioPrincipal.build(usuario.get());
	}
	
		

}
