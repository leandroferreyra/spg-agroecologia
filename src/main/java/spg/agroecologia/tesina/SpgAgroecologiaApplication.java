package spg.agroecologia.tesina;

import java.time.OffsetDateTime;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import spg.agroecologia.tesina.dtos.requests.ParametroEnum;
import spg.agroecologia.tesina.entities.Parametro;
import spg.agroecologia.tesina.entities.Quinta;
import spg.agroecologia.tesina.entities.Rol;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.enums.RolNombre;
import spg.agroecologia.tesina.repositories.ParametroRepository;
import spg.agroecologia.tesina.repositories.QuintaRepository;
import spg.agroecologia.tesina.repositories.RolRepository;
import spg.agroecologia.tesina.repositories.UsuarioRepository;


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
	private UsuarioRepository usuarioRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private ParametroRepository parametroRepository;
	
	@Autowired
	private QuintaRepository quintaRepository;
	
	@Override
	public void run(String... args) throws Exception {
		// Se crean los roles 
		Rol rolAdmin = new Rol();
		rolAdmin.setNombre(RolNombre.ROLE_ADMIN);
		Rol rolUser = new Rol();
		rolUser.setNombre(RolNombre.ROLE_USER);
		rolRepository.saveAll(Arrays.asList(rolAdmin,rolUser));
		
		// Se crea el primer usuario admin.
		// TODO -> Borrar esta creación de usuario.
		Usuario admin = new Usuario();
		admin.setNombre("Leandro");
		admin.setOrganizacion("Manos a la obra");
		admin.setEmail("admin@admin.com");
		admin.setFechaActualizacion(OffsetDateTime.now());
		admin.setFechaCreacion(OffsetDateTime.now());
		admin.setPassword(passwordEncoder.encode("admin"));
		Set<Rol> set = new HashSet<Rol>();
		set.add(rolUser);
		set.add(rolAdmin);
		admin.setRoles(set);
		usuarioRepository.save(admin);
		
		
		Parametro param1 = new Parametro();
		param1.setNombre(ParametroEnum.ROTACIONES_BIODIVERSIDAD.getNombre());
		param1.setHabilitado(true);
		
		Parametro param2 = new Parametro();
		param2.setNombre(ParametroEnum.COMBINACIONES.getNombre());
		param2.setHabilitado(true);
		
		Parametro param3 = new Parametro();
		param3.setNombre(ParametroEnum.BARRERAS_CAMPO.getNombre());
		param3.setHabilitado(true);
		
		parametroRepository.saveAll(Arrays.asList(param1,param2,param3));
		
		
		Quinta quinta = new Quinta();
		quinta.setNombreQuinta("Quinta 1");
		quinta.setNombreProductor("Productor");
		quinta.setDireccion("Direccion quinta");
		quinta.setSuperficieTotalCampo(10);
		quinta.setSuperficieTotalInvernaculo(10);
		quinta.setSuperficieAgroecologiaCampo(5);
		quinta.setSuperficieAgroecologiaInvernaculo(5);
		quinta.setComentarios("Comentarios acá");
		quinta.setFechaCreacion(OffsetDateTime.now());
		quinta.setFechaActualizacion(OffsetDateTime.now());
		quinta.setUsuarioOperacion("Leandro Ferreyra");
		quintaRepository.save(quinta);
	}
	
	
	

}