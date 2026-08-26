package spg.agroecologia.tesina.services.implementation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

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
import spg.agroecologia.tesina.services.RolService;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceImplTest {

	@Mock
	private UsuarioRepository repository;

	@Mock
	private PasswordEncoder passwordEncoder;

	@Mock
	private RolService rolService;

	@Mock
	private UsuarioToUsuarioResponse usuarioConverter;

	@Mock
	private EmailSenderService emailSenderService;

	@Mock
	private PosicionRepository posicionRepository;

	@InjectMocks
	private UsuarioServiceImpl service;

	private Usuario usuario(Long id, String email, boolean estado) {
		Usuario u = new Usuario();
		u.setId(id);
		u.setEmail(email);
		u.setNombre("Juan");
		u.setCelular("11111111");
		u.setEstado(estado);
		u.setRoles(new HashSet<>());
		return u;
	}

	@Test
	void getUsuarioDevuelveElUsuarioSiExiste() throws ResourceNotFoundExc {
		Usuario u = usuario(1L, "juan@test.com", true);
		when(repository.findById(1L)).thenReturn(Optional.of(u));
		when(usuarioConverter.convert(u)).thenReturn(UsuarioResponse.builder().id(1L).build());

		UsuarioResponse resultado = service.getUsuario(1L);

		assertThat(resultado.getId()).isEqualTo(1L);
	}

	@Test
	void getUsuarioLanzaExcepcionSiNoExiste() {
		when(repository.findById(1L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> service.getUsuario(1L)).isInstanceOf(ResourceNotFoundExc.class);
	}

	@Test
	void saveUsuarioLanzaExcepcionSiElEmailYaExiste() {
		Usuario u = usuario(null, "juan@test.com", true);
		when(repository.existsByEmail("juan@test.com")).thenReturn(true);

		assertThatThrownBy(() -> service.saveUsuario(u)).isInstanceOf(ConflictEmailExc.class);
		verify(repository, never()).save(any());
	}

	@Test
	void saveUsuarioAsignaRolUserYEnviaMailDeActivacion() throws ConflictEmailExc {
		Usuario u = usuario(null, "juan@test.com", true);
		u.setPassword("plain");
		Rol rolUser = new Rol(RolNombre.ROLE_USER);
		when(repository.existsByEmail("juan@test.com")).thenReturn(false);
		when(passwordEncoder.encode("plain")).thenReturn("hash");
		when(rolService.getRolByNombre(RolNombre.ROLE_USER)).thenReturn(Optional.of(rolUser));
		Usuario guardado = usuario(1L, "juan@test.com", true);
		when(repository.save(u)).thenReturn(guardado);

		service.saveUsuario(u);

		assertThat(u.getPassword()).isEqualTo("hash");
		assertThat(u.getRoles()).containsExactly(rolUser);
		verify(emailSenderService).sendEmail(eq("agroecologiaspg@gmail.com"), anyString(), anyString());
	}

	@Test
	void saveUsuarioAgregaTambienRolAdminSiCorresponde() throws ConflictEmailExc {
		Usuario u = usuario(null, "admin@test.com", true);
		u.setPassword("plain");
		Set<Rol> rolesSolicitados = new HashSet<>();
		rolesSolicitados.add(new Rol(RolNombre.ROLE_ADMIN));
		u.setRoles(rolesSolicitados);
		Rol rolUser = new Rol(RolNombre.ROLE_USER);
		Rol rolAdmin = new Rol(RolNombre.ROLE_ADMIN);
		when(repository.existsByEmail("admin@test.com")).thenReturn(false);
		when(passwordEncoder.encode("plain")).thenReturn("hash");
		when(rolService.getRolByNombre(RolNombre.ROLE_USER)).thenReturn(Optional.of(rolUser));
		when(rolService.getRolByNombre(RolNombre.ROLE_ADMIN)).thenReturn(Optional.of(rolAdmin));
		when(repository.save(u)).thenReturn(usuario(1L, "admin@test.com", true));

		service.saveUsuario(u);

		assertThat(u.getRoles()).containsExactlyInAnyOrder(rolUser, rolAdmin);
	}

	@Test
	void updateUsuarioLanzaExcepcionSiNoExiste() {
		Map<Object, Object> fields = new HashMap<>();

		when(repository.findById(1L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> service.updateUsuario(1L, fields)).isInstanceOf(ResourceNotFoundExc.class);
	}

	@Test
	void updateUsuarioActualizaLosCamposIndicados() throws ResourceNotFoundExc {
		Usuario u = usuario(1L, "juan@test.com", true);
		when(repository.findById(1L)).thenReturn(Optional.of(u));
		Map<Object, Object> fields = new HashMap<>();
		fields.put("nombre", "Nuevo Nombre");

		service.updateUsuario(1L, fields);

		assertThat(u.getNombre()).isEqualTo("Nuevo Nombre");
		verify(repository).save(u);
	}

	@Test
	void cambiarRolAdminLanzaExcepcionSiUsuarioNoExiste() {
		when(repository.findById(1L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> service.cambiarRolAdmin(1L, true)).isInstanceOf(ResourceNotFoundExc.class);
	}

	@Test
	void cambiarRolAdminLanzaExcepcionSiYaEsAdmin() {
		Rol rolAdmin = new Rol(RolNombre.ROLE_ADMIN);
		Usuario u = usuario(1L, "juan@test.com", true);
		u.getRoles().add(rolAdmin);
		when(repository.findById(1L)).thenReturn(Optional.of(u));
		when(rolService.getRolByNombre(RolNombre.ROLE_ADMIN)).thenReturn(Optional.of(rolAdmin));
		when(rolService.getRolByNombre(RolNombre.ROLE_USER)).thenReturn(Optional.of(new Rol(RolNombre.ROLE_USER)));

		assertThatThrownBy(() -> service.cambiarRolAdmin(1L, true)).isInstanceOf(BadRequestExc.class);
	}

	@Test
	void cambiarRolAdminAgregaRolAdminYEnviaMail() throws BadRequestExc, ResourceNotFoundExc {
		Rol rolAdmin = new Rol(RolNombre.ROLE_ADMIN);
		Rol rolUser = new Rol(RolNombre.ROLE_USER);
		Usuario u = usuario(1L, "juan@test.com", true);
		u.getRoles().add(rolUser);
		when(repository.findById(1L)).thenReturn(Optional.of(u));
		when(rolService.getRolByNombre(RolNombre.ROLE_ADMIN)).thenReturn(Optional.of(rolAdmin));
		when(rolService.getRolByNombre(RolNombre.ROLE_USER)).thenReturn(Optional.of(rolUser));

		service.cambiarRolAdmin(1L, true);

		assertThat(u.getRoles()).containsExactly(rolAdmin);
		verify(emailSenderService).sendEmail(eq("juan@test.com"), anyString(), anyString());
	}

	@Test
	void cambiarRolAdminLanzaExcepcionSiNoEsAdminYSeQuiereQuitar() {
		Rol rolAdmin = new Rol(RolNombre.ROLE_ADMIN);
		Rol rolUser = new Rol(RolNombre.ROLE_USER);
		Usuario u = usuario(1L, "juan@test.com", true);
		u.getRoles().add(rolUser);
		when(repository.findById(1L)).thenReturn(Optional.of(u));
		when(rolService.getRolByNombre(RolNombre.ROLE_ADMIN)).thenReturn(Optional.of(rolAdmin));
		when(rolService.getRolByNombre(RolNombre.ROLE_USER)).thenReturn(Optional.of(rolUser));

		assertThatThrownBy(() -> service.cambiarRolAdmin(1L, false)).isInstanceOf(BadRequestExc.class);
	}

	@Test
	void cambiarRolAdminQuitaRolAdmin() throws BadRequestExc, ResourceNotFoundExc {
		Rol rolAdmin = new Rol(RolNombre.ROLE_ADMIN);
		Rol rolUser = new Rol(RolNombre.ROLE_USER);
		Usuario u = usuario(1L, "juan@test.com", true);
		u.getRoles().add(rolAdmin);
		when(repository.findById(1L)).thenReturn(Optional.of(u));
		when(rolService.getRolByNombre(RolNombre.ROLE_ADMIN)).thenReturn(Optional.of(rolAdmin));
		when(rolService.getRolByNombre(RolNombre.ROLE_USER)).thenReturn(Optional.of(rolUser));

		service.cambiarRolAdmin(1L, false);

		assertThat(u.getRoles()).containsExactly(rolUser);
	}

	@Test
	void deleteUsuarioByIDLanzaExcepcionSiNoExiste() {
		when(repository.findById(1L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> service.deleteUsuarioByID(1L)).isInstanceOf(ResourceNotFoundExc.class);
	}

	@Test
	void deleteUsuarioByIDEliminaSiExiste() throws ResourceNotFoundExc {
		when(repository.findById(1L)).thenReturn(Optional.of(usuario(1L, "juan@test.com", true)));

		service.deleteUsuarioByID(1L);

		verify(repository).deleteById(1L);
	}

	@Test
	void existeEmailUsuarioDelegaEnElRepositorio() {
		when(repository.existsByEmail("juan@test.com")).thenReturn(true);

		assertThat(service.existeEmailUsuario("juan@test.com")).isTrue();
	}

	@Test
	void getUsuarioByEmailDelegaEnElRepositorio() {
		Usuario u = usuario(1L, "juan@test.com", true);
		when(repository.findByEmail("juan@test.com")).thenReturn(Optional.of(u));

		assertThat(service.getUsuarioByEmail("juan@test.com")).contains(u);
	}

	@Test
	void setearEstadoLanzaExcepcionSiIdEsNull() {
		assertThatThrownBy(() -> service.setearEstado(null, "ACTIVAR")).isInstanceOf(BadRequestExc.class);
	}

	@Test
	void setearEstadoLanzaExcepcionSiEstadoEsBlank() {
		assertThatThrownBy(() -> service.setearEstado(1, " ")).isInstanceOf(BadRequestExc.class);
	}

	@Test
	void setearEstadoLanzaExcepcionSiUsuarioNoExiste() {
		when(repository.findById(1L)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> service.setearEstado(1, "ACTIVAR")).isInstanceOf(ResourceNotFoundExc.class);
	}

	@Test
	void setearEstadoActivarLlamaAlRepositorioYEnviaMail() throws BadRequestExc, ResourceNotFoundExc {
		Usuario u = usuario(1L, "juan@test.com", false);
		when(repository.findById(1L)).thenReturn(Optional.of(u));

		service.setearEstado(1, "ACTIVAR");

		verify(repository, times(1)).activarUsuario(eq(1L), any());
		verify(repository, never()).desactivarUsuario(any(), any());
		verify(emailSenderService).sendEmail(eq("juan@test.com"), anyString(), anyString());
	}

	@Test
	void setearEstadoDesactivarLlamaAlRepositorioYEnviaMail() throws BadRequestExc, ResourceNotFoundExc {
		Usuario u = usuario(1L, "juan@test.com", true);
		when(repository.findById(1L)).thenReturn(Optional.of(u));

		service.setearEstado(1, "DESACTIVAR");

		verify(repository, times(1)).desactivarUsuario(eq(1L), any());
		verify(repository, never()).activarUsuario(any(), any());
	}

	@Test
	void envioNuevaClaveGeneraYEnviaUnaClaveNueva() {
		Usuario u = usuario(1L, "juan@test.com", true);
		when(passwordEncoder.encode(anyString())).thenReturn("hash-nuevo");

		service.envioNuevaClave(u);

		assertThat(u.getPassword()).isEqualTo("hash-nuevo");
		verify(repository).save(u);
		verify(emailSenderService).sendEmail(eq("juan@test.com"), anyString(), anyString());
	}

	@Test
	void getUsuariosActivosFiltraLosInactivos() {
		Usuario activo = usuario(1L, "activo@test.com", true);
		Usuario inactivo = usuario(2L, "inactivo@test.com", false);
		when(repository.findAll()).thenReturn(java.util.Arrays.asList(activo, inactivo));
		when(usuarioConverter.convert(activo)).thenReturn(UsuarioResponse.builder().id(1L).build());

		assertThat(service.getUsuariosActivos()).hasSize(1);
	}

	@Test
	void changePasswordLanzaExcepcionSiUsuarioNoExiste() {
		when(repository.findById(1L)).thenReturn(Optional.empty());
		ChangePasswordDTO dto = ChangePasswordDTO.builder().claveAnterior("a").claveNueva("b").build();

		assertThatThrownBy(() -> service.changePassword(1L, dto)).isInstanceOf(ResourceNotFoundExc.class);
	}

	@Test
	void changePasswordLanzaExcepcionSiLaClaveAnteriorNoCoincide() {
		Usuario u = usuario(1L, "juan@test.com", true);
		u.setPassword("hashViejo");
		when(repository.findById(1L)).thenReturn(Optional.of(u));
		when(passwordEncoder.matches("incorrecta", "hashViejo")).thenReturn(false);
		ChangePasswordDTO dto = ChangePasswordDTO.builder().claveAnterior("incorrecta").claveNueva("nueva").build();

		assertThatThrownBy(() -> service.changePassword(1L, dto)).isInstanceOf(BadRequestExc.class);
	}

	@Test
	void changePasswordActualizaLaClaveSiLaAnteriorEsCorrecta() throws BadRequestExc, ResourceNotFoundExc {
		Usuario u = usuario(1L, "juan@test.com", true);
		u.setPassword("hashViejo");
		when(repository.findById(1L)).thenReturn(Optional.of(u));
		when(passwordEncoder.matches("correcta", "hashViejo")).thenReturn(true);
		when(passwordEncoder.encode("nueva")).thenReturn("hashNuevo");
		ChangePasswordDTO dto = ChangePasswordDTO.builder().claveAnterior("correcta").claveNueva("nueva").build();

		service.changePassword(1L, dto);

		assertThat(u.getPassword()).isEqualTo("hashNuevo");
		verify(repository).save(u);
	}

	@Test
	void updateLanzaExcepcionSiUsuarioNoExiste() {
		when(repository.findById(1L)).thenReturn(Optional.empty());
		UsuarioDTO dto = UsuarioDTO.builder().nombre("Nuevo").celular("222").posicion(1).build();

		assertThatThrownBy(() -> service.update(1L, dto)).isInstanceOf(ResourceNotFoundExc.class);
	}

	@Test
	void updateLanzaExcepcionSiPosicionNoExiste() {
		Usuario u = usuario(1L, "juan@test.com", true);
		when(repository.findById(1L)).thenReturn(Optional.of(u));
		when(posicionRepository.findById(1L)).thenReturn(Optional.empty());
		UsuarioDTO dto = UsuarioDTO.builder().nombre("Nuevo").celular("222").posicion(1).build();

		assertThatThrownBy(() -> service.update(1L, dto)).isInstanceOf(ResourceNotFoundExc.class);
	}

	@Test
	void updateBorraLaOrganizacionSiLaPosicionEsConsumidor() throws ResourceNotFoundExc {
		Usuario u = usuario(1L, "juan@test.com", true);
		when(repository.findById(1L)).thenReturn(Optional.of(u));
		Posicion consumidor = new Posicion();
		consumidor.setId(1L);
		consumidor.setNombre("Consumidor/a");
		when(posicionRepository.findById(1L)).thenReturn(Optional.of(consumidor));
		UsuarioDTO dto = UsuarioDTO.builder().nombre("Nuevo").celular("222").posicion(1).organizacion("Deberia ser ignorada").build();

		service.update(1L, dto);

		assertThat(u.getOrganizacion()).isNull();
		assertThat(u.getPosicion()).isEqualTo(consumidor);
	}

	@Test
	void updateConservaLaOrganizacionSiLaPosicionNoEsConsumidor() throws ResourceNotFoundExc {
		Usuario u = usuario(1L, "juan@test.com", true);
		when(repository.findById(1L)).thenReturn(Optional.of(u));
		Posicion productor = new Posicion();
		productor.setId(2L);
		productor.setNombre("Productor/a");
		when(posicionRepository.findById(2L)).thenReturn(Optional.of(productor));
		UsuarioDTO dto = UsuarioDTO.builder().nombre("Nuevo").celular("222").posicion(2).organizacion("Mi organizacion").build();

		service.update(1L, dto);

		assertThat(u.getOrganizacion()).isEqualTo("Mi organizacion");
	}

}
