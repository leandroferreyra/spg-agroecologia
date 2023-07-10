package spg.agroecologia.tesina;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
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
import spg.agroecologia.tesina.entities.Posicion;
import spg.agroecologia.tesina.entities.PrincipioAgroecologico;
import spg.agroecologia.tesina.entities.Quinta;
import spg.agroecologia.tesina.entities.Rol;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.entities.Visita;
import spg.agroecologia.tesina.entities.VisitaParametro;
import spg.agroecologia.tesina.enums.RolNombre;
import spg.agroecologia.tesina.repositories.ParametroRepository;
import spg.agroecologia.tesina.repositories.PosicionRepository;
import spg.agroecologia.tesina.repositories.PrincipioAgroecologicoRepository;
import spg.agroecologia.tesina.repositories.QuintaRepository;
import spg.agroecologia.tesina.repositories.RolRepository;
import spg.agroecologia.tesina.repositories.UsuarioRepository;
import spg.agroecologia.tesina.repositories.VisitaRepository;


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
	
	@Autowired
	private PosicionRepository posicionRepository;
	
	@Autowired
	private VisitaRepository visitaRepository;
	
	@Autowired
	private PrincipioAgroecologicoRepository principioRepository;
	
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

		PrincipioAgroecologico principio1 = new PrincipioAgroecologico();
		principio1.setNombre("Mejorar la biodiversidad");
		principio1.setHabilitado(Boolean.TRUE);
		
		PrincipioAgroecologico principio2 = new PrincipioAgroecologico();
		principio2.setNombre("Fortalecimiento del suelo");
		principio2.setHabilitado(Boolean.TRUE);
		
		principioRepository.saveAll(Arrays.asList(principio1, principio2));
		
		// guardar repo
		
		Parametro param1 = new Parametro();
		param1.setNombre(ParametroEnum.ROTACIONES_BIODIVERSIDAD.getNombre());
		param1.setSituacionEsperable("No plantar la misma variedad. Rotar \n"
				+ "entre verduras de hoja/raíz/fruto, entre \n"
				+ "familias o variedades y con diferente \n"
				+ "suceptibilidad a plagas. Rotar cada vez \n"
				+ "que se planta");
		param1.setPrincipioAgroecologico(principio1);
		param1.setHabilitado(true);
		
		Parametro param2 = new Parametro();
		param2.setNombre(ParametroEnum.COMBINACIONES.getNombre());
		param2.setSituacionEsperable("Se planifica la combinación en cada \n"
				+ "surco según los cultivos disponibles. \n"
				+ "Se define en el momento de siembra \n"
				+ "o transplante.");
		param2.setPrincipioAgroecologico(principio2);
		param2.setHabilitado(true);
		
//		Parametro param3 = new Parametro();
//		param3.setNombre(ParametroEnum.BARRERAS_CAMPO.getNombre());
//		param3.setSituacionEsperable("Situacion esperable");
//		param3.setHabilitado(true);
//		
//		Parametro param4 = new Parametro();
//		param4.setNombre(ParametroEnum.ABONO_VERDE.getNombre());
//		param4.setSituacionEsperable("Situacion esperable");
//		param4.setHabilitado(true);
//		
//		Parametro param5 = new Parametro();
//		param5.setNombre(ParametroEnum.BARRERAS_INVERNACULO.getNombre());
//		param5.setSituacionEsperable("Situacion esperable");
//		param5.setHabilitado(true);
		
		parametroRepository.saveAll(Arrays.asList(param1, param2));
		
		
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
		
		VisitaParametro visitaParametro1 = new VisitaParametro();
		visitaParametro1.setParametro(param1);
		visitaParametro1.setNombre(param1.getNombre());
		visitaParametro1.setCumple(Boolean.TRUE);
		visitaParametro1.setAspiracionesFamiliares("Aspiraciones");
		visitaParametro1.setComentarios("Comentarios");
		visitaParametro1.setSugerencias("Sugerencias");
		
//		VisitaParametro visitaParametro2 = new VisitaParametro();
//		visitaParametro2.setParametro(param2);
//		visitaParametro2.setNombre(param2.getNombre());
//		visitaParametro2.setCumple(Boolean.TRUE);
//		visitaParametro2.setAspiracionesFamiliares("Aspiraciones");
//		visitaParametro2.setComentarios("Comentarios");
//		visitaParametro2.setSugerencias("Sugerencias");
		
		
		List<VisitaParametro> list = new ArrayList<>();
		list.add(visitaParametro1);
//		list.add(visitaParametro2);
		
		Visita visita = new Visita();
		visita.setFechaCreacion(OffsetDateTime.now());
		visita.setFechaActualizacion(OffsetDateTime.now());
		visita.setFechaVisita(OffsetDateTime.now().minusDays(2L));
		visita.setParametros(list);
		visita.setQuinta(quinta);
		visita.setUsuarioOperacion("Leandro Ferreyra");
		visita.setIntegrantes("Integrantes de la visita");
		visitaParametro1.setVisita(visita);
//		visitaParametro2.setVisita(visita);
		
		Visita visita2 = new Visita();
		visita2.setFechaCreacion(OffsetDateTime.now());
		visita2.setFechaActualizacion(OffsetDateTime.now());
		visita2.setFechaVisita(OffsetDateTime.now().minusDays(2L));
		visita2.setParametros(list);
		visita2.setQuinta(quinta);
		visita2.setUsuarioOperacion("Leandro Ferreyra");
		visita2.setIntegrantes("Integrantes de la visita");
		visitaParametro1.setVisita(visita2);
//		visitaParametro2.setVisita(visita2);
//		visitaRepository.saveAll(Arrays.asList(visita,visita2));
		
		Posicion p1 = new Posicion();
		p1.setNombre("Consumidor");
		p1.setHabilitado(Boolean.TRUE);
		
		Posicion p2 = new Posicion();
		p2.setNombre("Equipo técnico");
		p2.setHabilitado(Boolean.TRUE);

		Posicion p3 = new Posicion();
		p3.setNombre("Productor");
		p3.setHabilitado(Boolean.TRUE);
		
		Posicion p4 = new Posicion();
		p4.setNombre("Representante de organización");
		p4.setHabilitado(Boolean.TRUE);
		
		this.posicionRepository.saveAll(Arrays.asList(p1,p2,p3,p4));
		
		
	}
	
	
	

}