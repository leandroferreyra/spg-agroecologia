package spg.agroecologia.tesina.services;

import java.util.List;
import java.util.Optional;

import spg.agroecologia.tesina.dtos.requests.UsuarioDTO;
import spg.agroecologia.tesina.dtos.responses.UsuarioResponse;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.repositories.UsuarioRepository;


public interface UsuarioService {
	
	public List<UsuarioResponse> getUsuarios();
	
	public Optional<Usuario> getUsuario(Long id);
	
	public Optional<Usuario> getUsuarioByEmail(String email);
	
	public Usuario saveUsuario(Usuario usuario);
	
	public Usuario updateUsuario(Usuario usuario);
	
	public Usuario cambiarRolAdmin(Usuario usuario, Boolean rolAdmin) throws BadRequestExc;
	
//	public Usuario activarUsuario(Usuario usuario);
	
	public void deleteUsuarioByID(Long id);
	
	public Boolean existeEmailUsuario(String email);
	
}
