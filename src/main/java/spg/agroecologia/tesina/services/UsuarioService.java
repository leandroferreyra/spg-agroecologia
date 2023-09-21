package spg.agroecologia.tesina.services;

import java.util.List;
import java.util.Optional;

import spg.agroecologia.tesina.dtos.responses.UsuarioResponse;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ConflictEmailExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;


public interface UsuarioService {
	
	public List<UsuarioResponse> getUsuarios();
	
	public List<UsuarioResponse> getUsuariosActivos();
	
	public Usuario getUsuario(Long id) throws ResourceNotFoundExc;
	
	public Optional<Usuario> getUsuarioByEmail(String email);
	
	public void saveUsuario(Usuario usuario) throws ConflictEmailExc;
	
	public void updateUsuario(Usuario usuario);
	
	public void cambiarRolAdmin(Usuario usuario, Boolean rolAdmin) throws BadRequestExc;
	
//	public void activarUsuario(Integer usuarioId) throws BadRequestExc;
//	
//	public void desactivarUsuario(Integer usuarioId) throws BadRequestExc;
	
	public void setearEstado(Integer usuarioId, String estado) throws BadRequestExc;
	
	public void deleteUsuarioByID(Long id) throws ResourceNotFoundExc;
	
	public Boolean existeEmailUsuario(String email);

	public void updatePassword(Usuario usuario);
	
}
