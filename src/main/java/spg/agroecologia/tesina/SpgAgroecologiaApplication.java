package spg.agroecologia.tesina;

import java.util.Arrays;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import spg.agroecologia.tesina.entities.Posicion;
import spg.agroecologia.tesina.entities.Rol;
import spg.agroecologia.tesina.enums.PosicionNombre;
import spg.agroecologia.tesina.enums.RolNombre;
import spg.agroecologia.tesina.repositories.PosicionRepository;
import spg.agroecologia.tesina.repositories.RolRepository;


@SpringBootApplication
@EnableCaching
public class SpgAgroecologiaApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(SpgAgroecologiaApplication.class, args);
	}
	
	@Bean
	public PasswordEncoder encoder() {
	    return new BCryptPasswordEncoder();
	}
	
	@Autowired
	private RolRepository rolRepository;
	
	@Autowired
	private PosicionRepository posicionRepository;
	
	@Override
	public void run(String... args) throws Exception {
		
		Optional<Rol> optRolAdmin = this.rolRepository.findByNombre(RolNombre.ROLE_ADMIN);
		Optional<Rol> optRolUser= this.rolRepository.findByNombre(RolNombre.ROLE_USER);
		
		if (!optRolAdmin.isPresent()) {
			Rol rolAdmin = new Rol();
			rolAdmin.setNombre(RolNombre.ROLE_ADMIN);
			this.rolRepository.save(rolAdmin);
		}
		
		if (!optRolUser.isPresent()) {
			Rol rolUser = new Rol();
			rolUser.setNombre(RolNombre.ROLE_USER);
			this.rolRepository.save(rolUser);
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
		
		if (!optRepresentante.isPresent()) {
			Posicion p4 = new Posicion();
			p4.setNombre(PosicionNombre.REPRESENTANTE_DE_ORGANIZACION.getNombre());
			p4.setHabilitado(Boolean.TRUE);
			this.posicionRepository.save(p4);
		}
		
	}

	
}