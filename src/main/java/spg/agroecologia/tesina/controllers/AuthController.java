package spg.agroecologia.tesina.controllers;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.dtos.requests.ChangePasswordDTO;
import spg.agroecologia.tesina.dtos.requests.JwtDTO;
import spg.agroecologia.tesina.dtos.requests.LoginDTO;
import spg.agroecologia.tesina.dtos.requests.UsuarioDTO;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ConflictEmailExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.mappers.UsuarioDTOtoUsuario;
import spg.agroecologia.tesina.security.jwt.JwtProvider;
import spg.agroecologia.tesina.services.UsuarioService;
import spg.agroecologia.tesina.validations.LoginValidation;
import spg.agroecologia.tesina.validations.UsuariosValidation;

@Slf4j
@RestController
@RequestMapping("/auth")
public class AuthController {
	
	@Autowired
	private UsuarioService usuarioService;
	
	@Autowired
	private UsuariosValidation usuarioValidation;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	@Autowired
	AuthenticationManager authenticationManager;
	
	@Autowired
	JwtProvider jwtProvider;
	
	@Autowired
	private LoginValidation loginValidation;
	
	@Autowired
	UsuarioDTOtoUsuario usuarioMapper;
	
	
	@ApiOperation(value = "Guarda un usuario en la bbdd", notes="El correo no debe estar utilizado.")
	@PostMapping("/registro")
	@ResponseStatus(value = HttpStatus.OK)
	public void saveUsuario(@RequestBody UsuarioDTO usuario) throws BadRequestExc, ConflictEmailExc, ResourceNotFoundExc {
		log.info("Request received for POST [/register/]");
		this.usuarioValidation.validateUser(usuario);
		this.usuarioService.saveUsuario(this.usuarioMapper.map(usuario));
	}
	
	@ApiOperation(value = "Login con email y password")
	@PostMapping("/login")
	public ResponseEntity<JwtDTO> login(@RequestBody LoginDTO login) throws BadRequestExc {
		log.info("Request received for POST [/login/]");
		this.loginValidation.validateLogin(login);
		Authentication auth = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(login.getEmail(), login.getPassword()));
		SecurityContextHolder.getContext().setAuthentication(auth);
		String jwt = jwtProvider.generateToken(auth);
		UserDetails userDetails = (UserDetails) auth.getPrincipal();
		JwtDTO jwtDTO = new JwtDTO(jwt, userDetails.getUsername(), userDetails.getAuthorities());
		Optional<Usuario> usuario = this.usuarioService.getUsuarioByEmail(login.getEmail());
		if (usuario.get().getEstado().equals(Boolean.FALSE)) {
			throw new BadRequestExc("El email se encuentra deshabilitado. Revise su correo para activarlo.");
		}
		return new ResponseEntity<JwtDTO>(jwtDTO, HttpStatus.OK);
	}
	
	@ApiOperation(value = "Cambiar password manualmente")
	@PutMapping("/changePassword/{id}")
	@ResponseStatus(value = HttpStatus.OK)
	public void changePassword(@RequestBody ChangePasswordDTO changePasswordDTO, @PathVariable Long id) throws BadRequestExc, ResourceNotFoundExc, ConflictEmailExc {
		Usuario usuario = this.usuarioService.getUsuario(id);
		if (!passwordEncoder.matches(changePasswordDTO.getClaveAnterior(), usuario.getPassword())) {
			throw new BadRequestExc("La clave anterior no es correcta.");
		}
		usuario.setPassword(passwordEncoder.encode(changePasswordDTO.getClaveNueva()));
		this.usuarioService.updateUsuario(usuario);
	}

}
