package spg.agroecologia.tesina.services;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import spg.agroecologia.tesina.dtos.requests.ChangePasswordDTO;
import spg.agroecologia.tesina.dtos.requests.UsuarioDTO;
import spg.agroecologia.tesina.dtos.responses.UsuarioResponse;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ConflictEmailExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;


public interface UsuarioService {
	
	public List<UsuarioResponse> getUsuarios();
	
	public List<UsuarioResponse> getUsuariosActivos();
	
	public UsuarioResponse getUsuario(Long id) throws ResourceNotFoundExc;
	
	public Optional<Usuario> getUsuarioByEmail(String email);
	
	public void saveUsuario(Usuario usuario) throws ConflictEmailExc;
	
	public void updateUsuario(Long idUsuario, Map<Object, Object> fields) throws ResourceNotFoundExc;
	
	public void update(Long idUsuario, UsuarioDTO usuarioDTO) throws ResourceNotFoundExc;
	
	public void cambiarRolAdmin(Long idUsuario, Boolean rolAdmin) throws BadRequestExc, ResourceNotFoundExc;
	
	public void setearEstado(Integer usuarioId, String estado) throws BadRequestExc, ResourceNotFoundExc;
	
	public void deleteUsuarioByID(Long id) throws ResourceNotFoundExc;
	
	public Boolean existeEmailUsuario(String email);

	public void envioNuevaClave(Usuario usuario);
	
	public void changePassword(Long idUsuario, ChangePasswordDTO changePasswordDTO) throws ResourceNotFoundExc, BadRequestExc;
	
}
