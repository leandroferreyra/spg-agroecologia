package spg.agroecologia.tesina;

import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.google.common.collect.Lists;

import lombok.RequiredArgsConstructor;
import spg.agroecologia.tesina.entities.Posicion;
import spg.agroecologia.tesina.entities.Rol;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.enums.PosicionNombre;
import spg.agroecologia.tesina.enums.RolNombre;
import spg.agroecologia.tesina.repositories.PosicionRepository;
import spg.agroecologia.tesina.repositories.RolRepository;
import spg.agroecologia.tesina.repositories.UsuarioRepository;


@SpringBootApplication
@EnableCaching
@RequiredArgsConstructor
public class SpgAgroecologiaApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(SpgAgroecologiaApplication.class, args);
	}
	
	@Bean
	public PasswordEncoder encoder() {
	    return new BCryptPasswordEncoder();
	}
	
	private final RolRepository rolRepository;
	
	private final PosicionRepository posicionRepository;
	private final UsuarioRepository usuarioRepository;
	
	@Override
	public void run(String... args) throws Exception {
		
		Optional<Rol> optRolAdmin = this.rolRepository.findByNombre(RolNombre.ROLE_ADMIN);
		Optional<Rol> optRolUser= this.rolRepository.findByNombre(RolNombre.ROLE_USER);
		
		Rol rolAdmin = new Rol();
		if (!optRolAdmin.isPresent()) {
			rolAdmin.setNombre(RolNombre.ROLE_ADMIN);
			this.rolRepository.save(rolAdmin);
		} else {
			rolAdmin = optRolAdmin.get();
		}
		
		Rol rolUser = new Rol();
		if (!optRolUser.isPresent()) {
			rolUser.setNombre(RolNombre.ROLE_USER);
			this.rolRepository.save(rolUser);
		} else {
			rolUser = optRolUser.get();
		}
		
		Optional<Posicion> optConsumidor = this.posicionRepository.findByNombre(PosicionNombre.CONSUMIDOR.getNombre());
		Optional<Posicion> optEquipoTecnico = this.posicionRepository.findByNombre(PosicionNombre.EQUIPO_TECNICO.getNombre());
		Optional<Posicion> optProductor = this.posicionRepository.findByNombre(PosicionNombre.PRODUCTOR.getNombre());
		Optional<Posicion> optRepresentante = this.posicionRepository.findByNombre(PosicionNombre.REPRESENTANTE_DE_ORGANIZACION.getNombre());
		
		if (!optConsumidor.isPresent()) {
			Posicion p1 = new Posicion();
			p1.setNombre(PosicionNombre.CONSUMIDOR.getNombre());
			p1.setHabilitado(Boolean.TRUE);
			this.posicionRepository.save(p1);
		}
		
		if (!optEquipoTecnico.isPresent()) {
			Posicion p2 = new Posicion();
			p2.setNombre(PosicionNombre.EQUIPO_TECNICO.getNombre());
			p2.setHabilitado(Boolean.TRUE);
			this.posicionRepository.save(p2);
		}
		
		if (!optProductor.isPresent()) {
			Posicion p3 = new Posicion();
			p3.setNombre(PosicionNombre.PRODUCTOR.getNombre());
			p3.setHabilitado(Boolean.TRUE);
			this.posicionRepository.save(p3);
		}
		
		Posicion p4 = new Posicion();
		if (!optRepresentante.isPresent()) {
			p4.setNombre(PosicionNombre.REPRESENTANTE_DE_ORGANIZACION.getNombre());
			p4.setHabilitado(Boolean.TRUE);
			this.posicionRepository.save(p4);
		} else {
			p4 = optRepresentante.get();
		}
		
		
		Optional<Usuario> optUsuarioSuperAdmin= this.usuarioRepository.findByEmail("agroecologiaspg@gmail.com");
		Usuario superAdmin = new Usuario();
		if (!optUsuarioSuperAdmin.isPresent()) {
			superAdmin.setNombre("Super admin");
			superAdmin.setCelular("2216006006");
			superAdmin.setEstado(true);
			superAdmin.setEmail("agroecologiaspg@gmail.com");
			superAdmin.setPassword(encoder().encode("Agroecologiaspg1"));
			superAdmin.setPosicion(p4);
			superAdmin.setOrganizacion(" ");
			Set<Rol> roles = new HashSet<>();
			roles.add(rolAdmin);
			superAdmin.setRoles(roles);
			superAdmin.setFechaCreacion(OffsetDateTime.now());
			superAdmin.setFechaActualizacion(OffsetDateTime.now());
			this.usuarioRepository.save(superAdmin);
		}
	}

	
}