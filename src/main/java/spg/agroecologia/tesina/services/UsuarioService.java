package spg.agroecologia.tesina.services;

import java.util.List;
import java.util.Optional;

import spg.agroecologia.tesina.dtos.requests.UsuarioDTO;
import spg.agroecologia.tesina.entities.Usuario;


public interface UsuarioService {
	
	public List<Usuario> getAllUsuarios();
	
	public Optional<Usuario> getUsuario(Long id);
	
	public Optional<Usuario> getUsuarioByEmail(String email);
	
	public Usuario saveUsuario(UsuarioDTO t);
	
	public void deleteUsuarioByID(Long id);
	
	public Usuario updateStatusUsuarioByID(Usuario t);
	
	public Boolean existeEmailUsuario(String email);
	
}
