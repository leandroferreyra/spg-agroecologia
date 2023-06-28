package spg.agroecologia.tesina.controllers;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.util.ReflectionUtils;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.dtos.requests.UsuarioDTO;
import spg.agroecologia.tesina.dtos.responses.ResponseDTO;
import spg.agroecologia.tesina.dtos.responses.UsuarioResponse;
import spg.agroecologia.tesina.entities.Quinta;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ConflictEmailExc;
import spg.agroecologia.tesina.services.UsuarioService;
import spg.agroecologia.tesina.validations.UsuariosValidation;


@Slf4j
@RestController
@RequestMapping("/usuarios")
@CrossOrigin
public class UsuarioController {
	

	@Autowired
	private UsuarioService usuarioService;
	
	@Autowired
	private UsuariosValidation usuarioValidation;
	
	@ApiOperation(value = "Retorna todos los usuarios")
	@GetMapping("/")
	public ResponseEntity<ResponseDTO> getUsuarios() {
		log.info("Request received for GET [/usuarios/]");
		List<UsuarioResponse> usuarios= this.usuarioService.getUsuarios();
		if (usuarios.isEmpty()) {
			return new ResponseEntity<ResponseDTO>(new ResponseDTO(true, "No hay usuarios cargados.", HttpStatus.OK, usuarios), HttpStatus.OK);	
		}
		return new ResponseEntity<ResponseDTO>(new ResponseDTO(true, "Usuarios devueltos", HttpStatus.OK, usuarios), HttpStatus.OK);
	}
	
	@ApiOperation(value = "Retorna un usuario según su ID")
	@GetMapping("/{id}")
	public ResponseEntity<ResponseDTO> getUsuarioById(@PathVariable Long id) throws BadRequestExc {
		log.info("Request received for GET [/usuarios/:id]");
		Optional<Usuario> u= this.usuarioService.getUsuario(id);
		if (u.isPresent()) {
			Usuario usuario = u.get();
			return new ResponseEntity<ResponseDTO>(new ResponseDTO(true,"Usuario encontrado", HttpStatus.OK, new ArrayList<>(Arrays.asList(usuario))), HttpStatus.OK);
		}
		return new ResponseEntity<ResponseDTO>(new ResponseDTO(false,"No se encontró usuario con ID: "+id, HttpStatus.NOT_FOUND, new ArrayList<>()), HttpStatus.NOT_FOUND);
	}
	
//	@ApiOperation(value = "Activa el usuario pasado como parámetro")
//	@GetMapping("/activarUsuario/{id}")
//	public ResponseEntity<ResponseDTO> activarUsuarioById(@PathVariable Long id) throws BadRequestExc {
//		log.info("Request received for GET [/activarUsuario/:id]");
//		Optional<Usuario> u= this.usuarioService.getUsuario(id);
//		if (u.isPresent()) {
//			Usuario usuario = u.get();
//			Usuario usuarioActualizado = this.usuarioService.activarUsuario(usuario);
//			return new ResponseEntity<ResponseDTO>(new ResponseDTO(true,"Usuario activado", HttpStatus.OK, new ArrayList<>(Arrays.asList(usuarioActualizado))), HttpStatus.OK);
//		}
//		return new ResponseEntity<ResponseDTO>(new ResponseDTO(false,"No se encontró usuario con ID: "+id, HttpStatus.NOT_FOUND, new ArrayList<>()), HttpStatus.NOT_FOUND);
//	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Actualiza el estado de un usuario según su ID")
	@PatchMapping("/cambiarRolAdmin/{id}")
	public ResponseEntity<ResponseDTO> convertirEnAdmin(@PathVariable Long id, @RequestParam Boolean rolAdmin) throws BadRequestExc {
		log.info("Request received for Update [/usuarios/cambiarRolAdmin/:id?rolAdmin=]");
		this.usuarioValidation.validateID(id);
		Optional<Usuario> usuario = this.usuarioService.getUsuario(id);
		if (usuario.isPresent()) {
			Usuario usuarioActualizado = this.usuarioService.cambiarRolAdmin(usuario.get(), rolAdmin);
			return new ResponseEntity<ResponseDTO>(new ResponseDTO(true, "Usuario actualizado", HttpStatus.OK, new ArrayList<>(Arrays.asList(usuarioActualizado))),HttpStatus.OK);
		}
		return new ResponseEntity<ResponseDTO>(new ResponseDTO(false, "Usuario no existe con id "+id, HttpStatus.NOT_FOUND, new ArrayList<>()),HttpStatus.NOT_FOUND);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Elimina un usuario según su ID")
	@DeleteMapping("/deleteByID/{id}")
	public ResponseEntity<ResponseDTO> deleteByID(@PathVariable Long id) throws BadRequestExc {
		log.info("Request received for DELETE [/usuarios/deleteByID/:id]");
		this.usuarioValidation.validateID(id);
		Optional<Usuario> u = this.usuarioService.getUsuario(id);
		if (u.isPresent()) {
			this.usuarioService.deleteUsuarioByID(id);
			return new ResponseEntity<ResponseDTO>(new ResponseDTO(true, "Usuario eliminado", HttpStatus.OK, new ArrayList<>(Arrays.asList(u.get()))),HttpStatus.OK);
		}
		return new ResponseEntity<ResponseDTO>(new ResponseDTO(false, "Usuario no existe con id "+id, HttpStatus.NOT_FOUND, new ArrayList<>()),HttpStatus.NOT_FOUND);
	}
	
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Actualiza un usuario según su ID. Debe ser administrador. Puede actualizar nombre, organización y estado.")
	@PatchMapping("/updateUsuario/{id}")
	public ResponseEntity<ResponseDTO> updateUserByID(@PathVariable Long id, @RequestBody Map<Object, Object> fields) throws BadRequestExc {
		log.info("Request received for UPDATE(PATCH) [/quintas/updateUsuario/:id]");
		if (id == null) {
			log.error("El parámetro 'ID' es obligatorio.");
			throw new BadRequestExc("El parámetro 'ID' es obligatorio.");
		}
		Optional<Usuario> u = this.usuarioService.getUsuario(id);
		if (u.isPresent()) {
			fields.forEach((key, value) -> {
				Field field = ReflectionUtils.findField(Usuario.class, (String) key);
				field.setAccessible(true);
				ReflectionUtils.setField(field, u.get(), value);
			});
			Usuario usuarioActualizado = this.usuarioService.updateUsuario(u.get());
			return new ResponseEntity<ResponseDTO>(new ResponseDTO(true, "Usuario actualizado correctamente", HttpStatus.OK, new ArrayList<>(Arrays.asList(usuarioActualizado))),HttpStatus.OK);
		}
		return new ResponseEntity<ResponseDTO>(new ResponseDTO(false, "Usuario no existe con id "+id, HttpStatus.NOT_FOUND, new ArrayList<>()),HttpStatus.NOT_FOUND);
	}

}
