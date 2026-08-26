package spg.agroecologia.tesina.services.implementation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import spg.agroecologia.tesina.entities.Rol;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.enums.RolNombre;
import spg.agroecologia.tesina.services.UsuarioService;

@ExtendWith(MockitoExtension.class)
class UserDetailServiceImplTest {

	@Mock
	private UsuarioService usuarioService;

	@InjectMocks
	private UserDetailServiceImpl service;

	@Test
	void construyeUsuarioPrincipalSiElUsuarioExiste() {
		Usuario usuario = new Usuario();
		usuario.setNombre("Juan");
		usuario.setEmail("juan@test.com");
		usuario.setPassword("hash");
		Set<Rol> roles = new HashSet<>();
		roles.add(new Rol(RolNombre.ROLE_USER));
		usuario.setRoles(roles);
		when(usuarioService.getUsuarioByEmail("juan@test.com")).thenReturn(Optional.of(usuario));

		UserDetails userDetails = service.loadUserByUsername("juan@test.com");

		assertThat(userDetails.getUsername()).isEqualTo("juan@test.com");
		assertThat(userDetails.getPassword()).isEqualTo("hash");
		assertThat(userDetails.getAuthorities()).extracting("authority").containsExactly("ROLE_USER");
	}

	@Test
	void lanzaExcepcionSiElUsuarioNoExiste() {
		when(usuarioService.getUsuarioByEmail("noexiste@test.com")).thenReturn(Optional.empty());

		assertThatThrownBy(() -> service.loadUserByUsername("noexiste@test.com"))
				.isInstanceOf(UsernameNotFoundException.class);
	}

}
