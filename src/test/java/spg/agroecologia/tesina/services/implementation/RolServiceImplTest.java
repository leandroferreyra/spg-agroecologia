package spg.agroecologia.tesina.services.implementation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import spg.agroecologia.tesina.entities.Rol;
import spg.agroecologia.tesina.enums.RolNombre;
import spg.agroecologia.tesina.repositories.RolRepository;

@ExtendWith(MockitoExtension.class)
class RolServiceImplTest {

	@Mock
	private RolRepository rolRepository;

	@InjectMocks
	private RolServiceImpl service;

	@Test
	void getAllRolesDevuelveTodosLosRoles() {
		Rol admin = new Rol(RolNombre.ROLE_ADMIN);
		Rol user = new Rol(RolNombre.ROLE_USER);
		when(rolRepository.findAll()).thenReturn(Arrays.asList(admin, user));

		List<Rol> roles = service.getAllRoles();

		assertThat(roles).containsExactly(admin, user);
	}

	@Test
	void getRolByNombreDevuelveElRolEncontrado() {
		Rol admin = new Rol(RolNombre.ROLE_ADMIN);
		when(rolRepository.findByNombre(RolNombre.ROLE_ADMIN)).thenReturn(Optional.of(admin));

		Optional<Rol> resultado = service.getRolByNombre(RolNombre.ROLE_ADMIN);

		assertThat(resultado).contains(admin);
	}

	@Test
	void getRolByNombreDevuelveVacioSiNoExiste() {
		when(rolRepository.findByNombre(RolNombre.ROLE_ADMIN)).thenReturn(Optional.empty());

		Optional<Rol> resultado = service.getRolByNombre(RolNombre.ROLE_ADMIN);

		assertThat(resultado).isEmpty();
	}

	@Test
	void saveDelegaEnElRepositorio() {
		Rol rol = new Rol(RolNombre.ROLE_USER);

		service.save(rol);

		verify(rolRepository).save(rol);
	}

}
