package spg.agroecologia.tesina.servicesImpl;

import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.dtos.responses.UsuarioResponse;
import spg.agroecologia.tesina.entities.Rol;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.enums.RolNombre;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ConflictEmailExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.mappers.UsuarioToUsuarioResponse;
import spg.agroecologia.tesina.repositories.UsuarioRepository;
import spg.agroecologia.tesina.services.EmailSenderService;
import spg.agroecologia.tesina.services.RolService;
import spg.agroecologia.tesina.services.UsuarioService;

@Slf4j
@Service
public class UsuarioServiceImpl implements UsuarioService {
	
	
	private static final String SUBJECT_ACTIVA_CUENTA = "Activar cuenta";
	private static final String SUBJECT_CAMBIO_CLAVE = "Recuperá tu clave";
	
	private static final String MENSAJE_ACTIVA_CUENTA = "Activá la cuenta ahora haciendo click en el siguiente enlace -> http://localhost:4200/activacion/";
	private static final String MENSAJE_CAMBIO_CLAVE = "Ingresá con esta nueva clave. No olvides modificarla por una propia. Clave nueva: ";

	
	@Autowired
	private UsuarioRepository repository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	RolService rolService;
	
	@Autowired
	private UsuarioToUsuarioResponse usuarioConverter;
	
	@Autowired
	private EmailSenderService emailSenderService;


	@Transactional(readOnly = true)
	@Override
	public List<UsuarioResponse> getUsuarios() {
		List<Usuario> usuarios = (List<Usuario>) this.repository.findAll();
		List<UsuarioResponse> response = usuarios.stream()
				.map(this.usuarioConverter::convert)
				.collect(Collectors.toList());
		return response;
	}


	@Transactional(readOnly = true)
	@Override
	public Usuario getUsuario(Long id ) throws ResourceNotFoundExc {
		Optional<Usuario> optUsuario = this.repository.findById(id);
		if (!optUsuario.isPresent()) {
			throw new ResourceNotFoundExc("No se encontró usuario con id " + id);
		}
		return optUsuario.get();
	}


	@Transactional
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
//		this.emailSenderService.sendEmail(usuario.getEmail(), SUBJECT_ACTIVA_CUENTA, MENSAJE_ACTIVA_CUENTA + usuarioGuardado.getId());
		this.emailSenderService.sendEmail("lean224@hotmail.com", SUBJECT_ACTIVA_CUENTA, MENSAJE_ACTIVA_CUENTA + usuarioGuardado.getId());

	}


	@Transactional
	@Override
	public void updateUsuario(Usuario usuario) {
		usuario.setFechaActualizacion(OffsetDateTime.now());
		this.repository.save(usuario);
	}
	

	@Transactional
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


	@Transactional
	@Override
	public void deleteUsuarioByID(Long id) throws ResourceNotFoundExc {
		Optional<Usuario> u = this.repository.findById(id);
		if (!u.isPresent()) {
			throw new ResourceNotFoundExc("No existe el usuario que se quiere eliminar");
		}
		this.repository.deleteById(id);
	}


	@Transactional(readOnly = true)
	@Override
	public Boolean existeEmailUsuario(String email) {
		return this.repository.existsByEmail(email);
	}

	@Transactional(readOnly = true)
	@Override
	public Optional<Usuario> getUsuarioByEmail(String email) {
		return this.repository.findByEmail(email);
	}

//	@Transactional
//	@Override
//	public void activarUsuario(Integer usuarioId) throws BadRequestExc {
//		if (usuarioId== null) {
//			log.error("El parámetro 'ID' es obligatorio.");
//			throw new BadRequestExc("El parámetro 'ID' es obligatorio.");
//		}
//		this.repository.activarUsuario(usuarioId.longValue(), OffsetDateTime.now());
//	}

	//	@Transactional
//	@Override
//	public void desactivarUsuario(Integer usuarioId) throws BadRequestExc {
//		if (usuarioId== null) {
//			log.error("El parámetro 'ID' es obligatorio.");
//			throw new BadRequestExc("El parámetro 'ID' es obligatorio.");
//		}
//		this.repository.desactivarUsuario(usuarioId.longValue(), OffsetDateTime.now());
//	}
	
	@Transactional
	@Override
	public void setearEstado(Integer usuarioId, String estado) throws BadRequestExc {
		if (usuarioId== null) {
			log.error("El parámetro 'ID' es obligatorio.");
			throw new BadRequestExc("El parámetro 'ID' es obligatorio.");
		}
		if (StringUtils.isBlank(estado)) {
			throw new BadRequestExc("El parámetro 'estado' es obligatorio.");
		}
		if (estado.equals("ACTIVAR")) {
			this.repository.activarUsuario(usuarioId.longValue(), OffsetDateTime.now());
		} else {
			this.repository.desactivarUsuario(usuarioId.longValue(), OffsetDateTime.now());
		}
	}


	@Override
	public void updatePassword(Usuario usuario) {
		// Generar password
	    String characters = "abcdefghijklmnopqrstuvwxyz";
        int wordLength = 10; // Genera una longitud aleatoria entre 1 y 10
        StringBuilder randomWord = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < wordLength; i++) {
            int randomIndex = random.nextInt(characters.length());
            char randomChar = characters.charAt(randomIndex);
            randomWord.append(randomChar);
        }
		usuario.setPassword(passwordEncoder.encode(randomWord.toString()));
		usuario.setFechaActualizacion(OffsetDateTime.now());
		this.repository.save(usuario);
		
		this.emailSenderService.sendEmail(usuario.getEmail(), SUBJECT_CAMBIO_CLAVE, MENSAJE_CAMBIO_CLAVE + randomWord.toString());
		
	}







}
