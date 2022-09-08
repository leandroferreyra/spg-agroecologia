package spg.agroecologia.tesina.controllers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.dtos.UsuarioDTO;
import spg.agroecologia.tesina.dtos.responses.UsuarioResponse;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ConflictEmailExc;
import spg.agroecologia.tesina.services.UsuarioService;
import spg.agroecologia.tesina.validations.UsuariosValidation;


@Slf4j
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
	
//	private static final log log = logFactory.getlog(UsuarioController.class);


	@Autowired
	private UsuarioService usuarioService;
	
	@Autowired
	private UsuariosValidation usuarioValidation;
	
	@GetMapping("/")
	public ResponseEntity<UsuarioResponse> getUsuarios() {
		log.info("Request received for GET [/usuarios/]");
		List<Usuario> usuarios= this.usuarioService.getAllUsuarios();
		if (usuarios.isEmpty()) {
			return new ResponseEntity<UsuarioResponse>(new UsuarioResponse(true, "No hay usuarios cargados.", HttpStatus.OK, usuarios), HttpStatus.OK);	
		}
		return new ResponseEntity<UsuarioResponse>(new UsuarioResponse(true, "Usuarios devueltos", HttpStatus.OK, usuarios), HttpStatus.OK);
	}
	
	@ApiOperation(value = "Retorna un usuario según su ID")
	@GetMapping("/{id}")
	public ResponseEntity<UsuarioResponse> getUsuarioById(@PathVariable Long id) throws BadRequestExc {
		log.info("Request received for GET [/usuarios/:id]");
		Optional<Usuario> u= this.usuarioService.getUsuario(id);
		if (u.isPresent()) {
			Usuario usuario = u.get();
			return new ResponseEntity<UsuarioResponse>(new UsuarioResponse(true,"Usuario encontrado", HttpStatus.OK, new ArrayList<>(Arrays.asList(usuario))), HttpStatus.OK);
		}
		return new ResponseEntity<UsuarioResponse>(new UsuarioResponse(false,"No se encontró usuario con ID: "+id, HttpStatus.NOT_FOUND, new ArrayList<>()), HttpStatus.NOT_FOUND);
	}
	
	
//	@ApiOperation(value = "Guarda un usuario en la bbdd", notes="El usuario y el correo no deben estar utilizados.")
//	@PostMapping("/")
//	public ResponseEntity<UsuarioResponse> saveUsuario(@RequestBody UsuarioDTO usuario) throws BadRequestExc, ConflictEmailExc {
//		log.info("Request received for POST [/usuarios/]");
//		this.usuarioValidation.validateUser(usuario);
//		Boolean existeEmailUsuario = this.usuarioService.existeEmailUsuario(usuario.getEmail());
//		if (existeEmailUsuario) {
//			throw new ConflictEmailExc("El email ya se encuentra registrado.");
//		}
//		Usuario u= this.usuarioService.saveUsuario(usuario);
//		return new ResponseEntity<UsuarioResponse>(new UsuarioResponse(true, "Usuario guardado", HttpStatus.OK, new ArrayList<>(Arrays.asList(u))), HttpStatus.OK);
//	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Actualiza el estado de un usuario según su ID")
	@PatchMapping("/updateStatusByID/{id}")
	public ResponseEntity<UsuarioResponse> updateStatusByID(@PathVariable Long id) throws BadRequestExc {
		log.info("Request received for Update [/usuarios/updateStatusByID/:id]");
		this.usuarioValidation.validateID(id);
		Optional<Usuario> u = this.usuarioService.getUsuario(id);
		if (u.isPresent()) {
			Usuario usuarioActualizado = this.usuarioService.updateStatusUsuarioByID(u.get());
			return new ResponseEntity<UsuarioResponse>(new UsuarioResponse(true, "Usuario actualizado", HttpStatus.OK, new ArrayList<>(Arrays.asList(usuarioActualizado))),HttpStatus.OK);
		}
		return new ResponseEntity<UsuarioResponse>(new UsuarioResponse(false, "Usuario no existe con id "+id, HttpStatus.NOT_FOUND, new ArrayList<>()),HttpStatus.NOT_FOUND);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Elimina un usuario según su ID")
	@DeleteMapping("/deleteByID/{id}")
	public ResponseEntity<UsuarioResponse> deleteByID(@PathVariable Long id) throws BadRequestExc {
		log.info("Request received for DELETE [/usuarios/deleteByID/:id]");
		this.usuarioValidation.validateID(id);
		Optional<Usuario> u = this.usuarioService.getUsuario(id);
		if (u.isPresent()) {
			this.usuarioService.deleteUsuarioByID(id);
			return new ResponseEntity<UsuarioResponse>(new UsuarioResponse(true, "Usuario eliminado", HttpStatus.OK, new ArrayList<>(Arrays.asList(u.get()))),HttpStatus.OK);
		}
		return new ResponseEntity<UsuarioResponse>(new UsuarioResponse(false, "Usuario no existe con id "+id, HttpStatus.NOT_FOUND, new ArrayList<>()),HttpStatus.NOT_FOUND);
	}

}
