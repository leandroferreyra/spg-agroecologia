package spg.agroecologia.tesina.services.implementation;

import java.lang.reflect.Field;
import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ReflectionUtils;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.dtos.requests.ChangePasswordDTO;
import spg.agroecologia.tesina.dtos.requests.UsuarioDTO;
import spg.agroecologia.tesina.dtos.responses.UsuarioResponse;
import spg.agroecologia.tesina.entities.Posicion;
import spg.agroecologia.tesina.entities.Rol;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.enums.RolNombre;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ConflictEmailExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.mappers.UsuarioToUsuarioResponse;
import spg.agroecologia.tesina.repositories.PosicionRepository;
import spg.agroecologia.tesina.repositories.UsuarioRepository;
import spg.agroecologia.tesina.services.EmailSenderService;
import spg.agroecologia.tesina.services.PosicionService;
import spg.agroecologia.tesina.services.RolService;
import spg.agroecologia.tesina.services.UsuarioService;

@Slf4j
@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

	private static final String ACTIVAR = "ACTIVAR";
	private static final String SUBJECT_ADMIN_ACTIVAR_CUENTA = "Activar cuenta de usuario";

	private static final String SUBJECT_CUENTA_ACTIVADA = "Cuenta activada";
	private static final String SUBJECT_CUENTA_DESACTIVADA = "Cuenta desactivada";

	private static final String SUBJECT_CAMBIO_CLAVE = "Recuperá tu clave";

	private static final String MENSAJE_ACTIVA_CUENTA = "Activá la cuenta ahora haciendo click en el siguiente enlace -> https://spg-agroecologia.abrilit.ar/#/activacion/";
	private static final String MENSAJE_CUENTA_ACTIVADA = "Tu cuenta ha sido activada";
	private static final String MENSAJE_CUENTA_DESACTIVADA = "Tu cuenta ha sido desactivada";
	private static final String MENSAJE_CAMBIO_CLAVE = "Ingresá con esta nueva clave. No olvides modificarla por una propia. Clave nueva: ";

	private final UsuarioRepository repository;
	private final PasswordEncoder passwordEncoder;
	private final RolService rolService;
	private final UsuarioToUsuarioResponse usuarioConverter;
	private final EmailSenderService emailSenderService;
	private final PosicionRepository posicionRepository;

	@Transactional(readOnly = true)
	@Override
	public List<UsuarioResponse> getUsuarios() {
		List<Usuario> usuarios = (List<Usuario>) this.repository.findAll();
		List<UsuarioResponse> response = usuarios.stream().map(this.usuarioConverter::convert)
				.collect(Collectors.toList());
		return response;
	}

	@Transactional(readOnly = true)
	@Override
	public UsuarioResponse getUsuario(Long id) throws ResourceNotFoundExc {
		Optional<Usuario> optUsuario = this.repository.findById(id);
		if (!optUsuario.isPresent()) {
			throw new ResourceNotFoundExc("No se encontró usuario con id " + id);
		}
		return this.usuarioConverter.convert(optUsuario.get());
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
		// TODO reemplazar por email del admin.
		this.emailSenderService.sendEmail("agroecologiaspg@gmail.com", SUBJECT_ADMIN_ACTIVAR_CUENTA,
				MENSAJE_ACTIVA_CUENTA + usuarioGuardado.getId());
	}

	@Transactional
	@Override
	public void updateUsuario(Long idUsuario, Map<Object, Object> fields) throws ResourceNotFoundExc {
		Optional<Usuario> u = this.repository.findById(idUsuario);
		if (!u.isPresent()) {
			throw new ResourceNotFoundExc("Usuario no encontrado");
		}
		fields.forEach((key, value) -> {
			Field field = ReflectionUtils.findField(Usuario.class, (String) key);
			field.setAccessible(true);
			ReflectionUtils.setField(field, u, value);
		});
		u.get().setFechaActualizacion(OffsetDateTime.now());
		this.repository.save(u.get());
	}

	@Transactional
	@Override
	public void cambiarRolAdmin(Long idUsuario, Boolean rolAdmin) throws BadRequestExc, ResourceNotFoundExc {
		Optional<Usuario> usuario = this.repository.findById(idUsuario);
		if (!usuario.isPresent()) {
			throw new ResourceNotFoundExc("Usuario no encontrado.");
		}
		String subject;
		String mensaje;
		Rol rolAdmnistrador = rolService.getRolByNombre(RolNombre.ROLE_ADMIN).get();
		Rol rolUsuario = rolService.getRolByNombre(RolNombre.ROLE_USER).get();
		if (rolAdmin) {
			if (usuario.get().getRoles().contains(rolAdmnistrador)) {
				throw new BadRequestExc("El usuario ya posee rol administrador.");
			}
			Set<Rol> roles = new HashSet<Rol>();
			roles.add(rolAdmnistrador);
			usuario.get().setRoles(roles);
			subject = "Nuevo rol admin agregado";
			mensaje = "Su cuenta tiene el nuevo rol de administrador/a";
		} else {
			if (!usuario.get().getRoles().contains(rolAdmnistrador)) {
				throw new BadRequestExc("El usuario no posee rol administrador.");
			}
			Set<Rol> roles = new HashSet<Rol>();
			roles.add(rolUsuario);
			usuario.get().setRoles(roles);
			subject = "Rol admin removido";
			mensaje = "Se ha removido el rol administrador/a de su cuenta";
		}
		this.repository.save(usuario.get());
		this.emailSenderService.sendEmail(usuario.get().getEmail(), subject, mensaje);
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

	@Transactional
	@Override
	public void setearEstado(Integer usuarioId, String estado) throws BadRequestExc, ResourceNotFoundExc {
		if (usuarioId == null) {
			log.error("El parámetro 'ID' es obligatorio.");
			throw new BadRequestExc("El parámetro 'ID' es obligatorio.");
		}
		if (StringUtils.isBlank(estado)) {
			throw new BadRequestExc("El parámetro 'estado' es obligatorio.");
		}
		Optional<Usuario> usuario = this.repository.findById(usuarioId.longValue());
		if (!usuario.isPresent()) {
			throw new ResourceNotFoundExc("Usuario no encontrado.");
		}
		if (ACTIVAR.equals(estado)) {
			this.repository.activarUsuario(usuarioId.longValue(), OffsetDateTime.now());
			this.emailSenderService.sendEmail(usuario.get().getEmail(), SUBJECT_CUENTA_ACTIVADA,
					MENSAJE_CUENTA_ACTIVADA);
		} else {
			this.repository.desactivarUsuario(usuarioId.longValue(), OffsetDateTime.now());
			this.emailSenderService.sendEmail(usuario.get().getEmail(), SUBJECT_CUENTA_DESACTIVADA,
					MENSAJE_CUENTA_DESACTIVADA);
		}
	}

	@Override
	public void envioNuevaClave(Usuario usuario) {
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

		this.emailSenderService.sendEmail(usuario.getEmail(), SUBJECT_CAMBIO_CLAVE,
				MENSAJE_CAMBIO_CLAVE + randomWord.toString());

	}

	@Transactional(readOnly = true)
	@Override
	public List<UsuarioResponse> getUsuariosActivos() {
		List<Usuario> usuarios = (List<Usuario>) this.repository.findAll();
		List<UsuarioResponse> response = usuarios.stream().filter(usuario -> Boolean.TRUE.equals(usuario.getEstado()))
				.map(this.usuarioConverter::convert).collect(Collectors.toList());
		return response;
	}

	@Override
	public void changePassword(Long idUsuario, ChangePasswordDTO changePasswordDTO)
			throws ResourceNotFoundExc, BadRequestExc {
		Optional<Usuario> usuario = this.repository.findById(idUsuario);
		if (!usuario.isPresent()) {
			throw new ResourceNotFoundExc("Usuario no encontrado");
		}
		if (!passwordEncoder.matches(changePasswordDTO.getClaveAnterior(), usuario.get().getPassword())) {
			throw new BadRequestExc("La clave anterior no es correcta.");
		}
		usuario.get().setPassword(passwordEncoder.encode(changePasswordDTO.getClaveNueva()));
		this.repository.save(usuario.get());

	}

	@Transactional
	@Override
	public void update(Long idUsuario, UsuarioDTO usuarioDTO) throws ResourceNotFoundExc {
		Optional<Usuario> usuario = this.repository.findById(idUsuario);
		if (!usuario.isPresent()) {
			throw new ResourceNotFoundExc("Usuario no encontrado");
		}
		usuario.get().setCelular(usuarioDTO.getCelular());
		usuario.get().setNombre(usuarioDTO.getNombre());
		Optional<Posicion> posicion = posicionRepository.findById(usuarioDTO.getPosicion().longValue());
		if (!posicion.isPresent()) {
			throw new ResourceNotFoundExc("Posición no encontrada.");
		}
		usuario.get().setPosicion(posicion.get());
		if ("Consumidor/a".equals(posicion.get().getNombre())) {
			usuario.get().setOrganizacion(null);
		} else {
			usuario.get().setOrganizacion(usuarioDTO.getOrganizacion());
		}
		this.repository.save(usuario.get());
	}

}
