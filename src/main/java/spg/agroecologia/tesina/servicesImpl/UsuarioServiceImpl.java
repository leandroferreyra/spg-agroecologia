package spg.agroecologia.tesina.servicesImpl;

import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import spg.agroecologia.tesina.dtos.requests.UsuarioDTO;
import spg.agroecologia.tesina.dtos.responses.UsuarioResponse;
import spg.agroecologia.tesina.entities.Rol;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.enums.RolNombre;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ConflictEmailExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.mappers.UsuarioConverter;
import spg.agroecologia.tesina.mappers.UsuarioDTOtoUsuario;
import spg.agroecologia.tesina.repositories.UsuarioRepository;
import spg.agroecologia.tesina.services.EmailSenderService;
import spg.agroecologia.tesina.services.RolService;
import spg.agroecologia.tesina.services.UsuarioService;

@Service
@Transactional
public class UsuarioServiceImpl implements UsuarioService {
	
	
	private static final String ESTADO_DESHABILITADO = "0";
	private static final String ESTADO_HABILITADO = "1";
	
	private static final String SUBJECT = "Activá tu cuenta!";
	
	
	//TODO -> cambiar url del endpoint por url del front.
	private static final String MENSAJE = "Activá tu cuenta ahora haciendo click en el siguiente enlace -> http://localhost:8080/tesina/usuarios/activarUsuario/";
	
	
	
	@Autowired
	private UsuarioRepository repository;
	
	@Autowired
	private UsuarioDTOtoUsuario usuarioMapper;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	RolService rolService;
	
	@Autowired
	private UsuarioConverter usuarioConverter;
	
	@Autowired
	private EmailSenderService emailSenderService;
	
	@Override
	public List<UsuarioResponse> getUsuarios() {
		List<Usuario> usuarios = (List<Usuario>) this.repository.findAll();
		List<UsuarioResponse> response = usuarios.stream()
				.map(this.usuarioConverter::convert)
				.collect(Collectors.toList());
		return response;
	}

	@Override
	public Usuario getUsuario(Long id ) throws ResourceNotFoundExc {
		Optional<Usuario> optUsuario = this.repository.findById(id);
		if (!optUsuario.isPresent()) {
			throw new ResourceNotFoundExc("No se encontró usuario con id " + id);
		}
		return optUsuario.get();
	}

	@Override
	public void saveUsuario(Usuario usuario) throws ConflictEmailExc {
		Boolean existeEmailUsuario = this.existeEmailUsuario(usuario.getEmail());
		if (existeEmailUsuario) {
			throw new ConflictEmailExc("El email ya se encuentra registrado.");
		}
		
		usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
		Set<Rol> roles = new HashSet<>();
		roles.add(rolService.getRolByNombre(RolNombre.ROLE_USER).get());
		boolean isAdmin = usuario.getRoles().stream().anyMatch(rol -> rol.getNombre().equals(RolNombre.ROLE_ADMIN));
		if (isAdmin) {
			roles.add(rolService.getRolByNombre(RolNombre.ROLE_ADMIN).get());
		}
		usuario.setRoles(roles);
		Usuario usuarioGuardado = this.repository.save(usuario);
//		this.emailSenderService.sendEmail(usuario.getEmail(), SUBJECT, MENSAJE + usuarioGuardado.getId());
	}
	
	@Override
	public void updateUsuario(Usuario usuario) {
		usuario.setFechaActualizacion(OffsetDateTime.now());
		this.repository.save(usuario);
	}
	
	@Override
	public void cambiarRolAdmin(Usuario usuario, Boolean rolAdmin) throws BadRequestExc {
		Rol rol = rolService.getRolByNombre(RolNombre.ROLE_ADMIN).get();
		if (rolAdmin) {
			if (usuario.getRoles().contains(rol)) {
				throw new BadRequestExc("El usuario ya posee rol administrador.");
			} 
			usuario.getRoles().add(rol);
		} else {
			if (!usuario.getRoles().contains(rol)) {
				throw new BadRequestExc("El usuario no posee rol administrador.");
			}
			usuario.getRoles().remove(rol);
		}
		this.repository.save(usuario);
	}

	@Override
	public void deleteUsuarioByID(Long id) throws ResourceNotFoundExc {
		Optional<Usuario> u = this.repository.findById(id);
		if (!u.isPresent()) {
			throw new ResourceNotFoundExc("No existe el usuario que se quiere eliminar");
		}
		this.repository.deleteById(id);
	}


	@Override
	public Boolean existeEmailUsuario(String email) {
		return this.repository.existsByEmail(email);
	}

	@Override
	public Optional<Usuario> getUsuarioByEmail(String email) {
		return this.repository.findByEmail(email);
	}

//	@Override
//	public Usuario activarUsuario(Usuario usuario) {
//		usuario.setEstado(ESTADO_HABILITADO);
//		this.repository.activarUsuario(usuario.getId(), OffsetDateTime.now());
//		return usuario;
//	}







}
