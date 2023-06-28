package spg.agroecologia.tesina.controllers;

import java.util.ArrayList;
import java.util.Arrays;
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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.dtos.requests.JwtDTO;
import spg.agroecologia.tesina.dtos.requests.LoginDTO;
import spg.agroecologia.tesina.dtos.requests.UsuarioDTO;
import spg.agroecologia.tesina.dtos.responses.ResponseDTO;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ConflictEmailExc;
import spg.agroecologia.tesina.mappers.UsuarioDTOtoUsuario;
import spg.agroecologia.tesina.security.jwt.JwtProvider;
import spg.agroecologia.tesina.services.EmailSenderService;
import spg.agroecologia.tesina.services.UsuarioService;
import spg.agroecologia.tesina.validations.LoginValidation;
import spg.agroecologia.tesina.validations.UsuariosValidation;

@Slf4j
@RestController
@RequestMapping("/auth")
@CrossOrigin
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
	
	
	private static final String ESTADO_DESHABILITADO = "0";
	private static final String ESTADO_HABILITADO = "1";
	
	@ApiOperation(value = "Guarda un usuario en la bbdd", notes="El usuario y el correo no deben estar utilizados.")
	@PostMapping("/registro")
	public ResponseEntity<ResponseDTO> saveUsuario(@RequestBody UsuarioDTO usuario) throws BadRequestExc, ConflictEmailExc {
		log.info("Request received for POST [/register/]");
		this.usuarioValidation.validateUser(usuario);
		Boolean existeEmailUsuario = this.usuarioService.existeEmailUsuario(usuario.getEmail());
		if (existeEmailUsuario) {
			throw new ConflictEmailExc("El email ya se encuentra registrado.");
		}
		Usuario u= this.usuarioService.saveUsuario(this.usuarioMapper.map(usuario));
		return new ResponseEntity<ResponseDTO>(new ResponseDTO(true, "Usuario guardado", HttpStatus.OK, new ArrayList<>(Arrays.asList(u))), HttpStatus.OK);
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
//		if (usuario.get().getEstado().equals(ESTADO_DESHABILITADO)) {
//			throw new BadRequestExc("El email se encuentra deshabilitado.");
//		}
		return new ResponseEntity<JwtDTO>(jwtDTO, HttpStatus.OK);
	}
	
	

}
