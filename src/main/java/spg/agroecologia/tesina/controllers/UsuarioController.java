package spg.agroecologia.tesina.controllers;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.dtos.requests.ChangePasswordDTO;
import spg.agroecologia.tesina.dtos.requests.UsuarioDTO;
import spg.agroecologia.tesina.dtos.responses.UsuarioResponse;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ConflictEmailExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.services.UsuarioService;
import spg.agroecologia.tesina.validations.UsuariosValidation;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
	
	private final UsuarioService usuarioService;
	private final UsuariosValidation usuarioValidation;
	
	@ApiOperation(value = "Retorna todos los usuarios")
	@GetMapping("/")
	@ResponseStatus(value = HttpStatus.OK)
	public List<UsuarioResponse> getUsuarios() {
		return this.usuarioService.getUsuarios();
	}
	
	@ApiOperation(value = "Retorna todos los usuarios activos")
	@GetMapping("/activos")
	@ResponseStatus(value = HttpStatus.OK)
	public List<UsuarioResponse> getUsuariosActivos() {
		 return this.usuarioService.getUsuariosActivos();
	}
	
	@ApiOperation(value = "Retorna un usuario según su ID")
	@GetMapping("/{id}")
	@ResponseStatus(value = HttpStatus.OK)
	public UsuarioResponse getUsuarioById(@PathVariable Long id) throws BadRequestExc, ResourceNotFoundExc {
		return this.usuarioService.getUsuario(id);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Actualiza un usuario según su ID. Debe ser administrador. Puede actualizar nombre, celular, posición y organización")
	@PutMapping("/{id}")
	@ResponseStatus(value = HttpStatus.OK)
	public void update(@PathVariable Long id, @RequestBody UsuarioDTO usuarioDTO) throws BadRequestExc, ResourceNotFoundExc {
		if (id == null) {
			log.error("El parámetro 'ID' es obligatorio.");
			throw new BadRequestExc("El parámetro 'ID' es obligatorio.");
		}
		this.usuarioService.update(id, usuarioDTO);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Setea el estado(activa o desactiva) del usuario pasado como parámetro")
	@PutMapping("/estado/{id}/{estado}")
	public void activacion(@PathVariable Integer id, @PathVariable String estado) throws BadRequestExc, ResourceNotFoundExc {
		this.usuarioService.setearEstado(id, estado);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Agrega o remueve el rol de admin de un usuario")
	@PutMapping("/cambiarRolAdmin/{id}")
	@ResponseStatus(value = HttpStatus.OK)
	public void convertirEnAdmin(@PathVariable Long id, @RequestParam Boolean rolAdmin) throws BadRequestExc, ResourceNotFoundExc {
		this.usuarioValidation.validateID(id);
		this.usuarioService.cambiarRolAdmin(id, rolAdmin);
	}
	
	@ApiOperation(value = "Envia por mail la nueva clave de un usuario")
	@PutMapping("/sendNewPassword/{email}")
	@ResponseStatus(value = HttpStatus.OK)
	public void convertirEnAdmin(@PathVariable String email) throws BadRequestExc, ResourceNotFoundExc {
		if (StringUtils.isBlank(email)) {
			throw new BadRequestExc("Email es obligatorio");
		}
		Optional<Usuario> usuario = this.usuarioService.getUsuarioByEmail(email);
		if (!usuario.isPresent()) {
			throw new ResourceNotFoundExc("No se encuentra usuario con email: " + email);
		}
		this.usuarioService.envioNuevaClave(usuario.get());
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Elimina un usuario según su ID")
	@DeleteMapping("/deleteByID/{id}")
	@ResponseStatus(value = HttpStatus.OK)
	public void deleteByID(@PathVariable Long id) throws BadRequestExc, ResourceNotFoundExc {
		this.usuarioValidation.validateID(id);
		this.usuarioService.deleteUsuarioByID(id);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Actualiza un usuario según su ID. Debe ser administrador. Puede actualizar nombre, organización y estado.")
	@PatchMapping("/updateUsuario/{id}")
	@ResponseStatus(value = HttpStatus.OK)
	public void updateUserByID(@PathVariable Long id, @RequestBody Map<Object, Object> fields) throws BadRequestExc, ResourceNotFoundExc {
		if (id == null) {
			log.error("El parámetro 'ID' es obligatorio.");
			throw new BadRequestExc("El parámetro 'ID' es obligatorio.");
		}
		this.usuarioService.updateUsuario(id, fields);
	}
	
	@ApiOperation(value = "Cambiar password manualmente")
	@PutMapping("/changePassword/{id}")
	@ResponseStatus(value = HttpStatus.OK)
	public void changePassword(@RequestBody ChangePasswordDTO changePasswordDTO, @PathVariable Long id) throws BadRequestExc, ResourceNotFoundExc, ConflictEmailExc {
		this.usuarioService.changePassword(id, changePasswordDTO);
	}
}
