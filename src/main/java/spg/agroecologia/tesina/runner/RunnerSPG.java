package spg.agroecologia.tesina.runner;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.google.common.collect.Lists;

import lombok.RequiredArgsConstructor;
import spg.agroecologia.tesina.entities.Parametro;
import spg.agroecologia.tesina.entities.Posicion;
import spg.agroecologia.tesina.entities.PrincipioAgroecologico;
import spg.agroecologia.tesina.entities.Quinta;
import spg.agroecologia.tesina.entities.Rol;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.entities.Visita;
import spg.agroecologia.tesina.entities.VisitaParametro;
import spg.agroecologia.tesina.enums.EstadoVisita;
import spg.agroecologia.tesina.enums.PosicionNombre;
import spg.agroecologia.tesina.enums.RolNombre;
import spg.agroecologia.tesina.repositories.ParametroRepository;
import spg.agroecologia.tesina.repositories.PosicionRepository;
import spg.agroecologia.tesina.repositories.PrincipioAgroecologicoRepository;
import spg.agroecologia.tesina.repositories.QuintaRepository;
import spg.agroecologia.tesina.repositories.RolRepository;
import spg.agroecologia.tesina.repositories.UsuarioRepository;
import spg.agroecologia.tesina.repositories.VisitaRepository;
import spg.agroecologia.tesina.services.ParametroService;

@Component
@RequiredArgsConstructor
public class RunnerSPG implements CommandLineRunner {
	
	private final UsuarioRepository usuarioRepository;
	private final PosicionRepository posicionRepository;
	private final RolRepository rolRepository;
	private final PasswordEncoder encoder;
	private final QuintaRepository quintaRepository;
	private final VisitaRepository visitaRepository;
	private final PrincipioAgroecologicoRepository principioAgroecologicoRepository;
	private final ParametroRepository parametroRepository;
	
	@Override
	public void run(String... args) throws Exception {
		
		Optional<Posicion> optConsumidor = this.posicionRepository.findByNombre(PosicionNombre.CONSUMIDOR.getNombre());
		Optional<Posicion> optEquipoTecnico = this.posicionRepository.findByNombre(PosicionNombre.EQUIPO_TECNICO.getNombre());
		Optional<Posicion> optProductor = this.posicionRepository.findByNombre(PosicionNombre.PRODUCTOR.getNombre());
		Optional<Posicion> optRepresentante = this.posicionRepository.findByNombre(PosicionNombre.REPRESENTANTE_DE_ORGANIZACION.getNombre());
		
		Optional<Rol> optRolUser= this.rolRepository.findByNombre(RolNombre.ROLE_USER);
		
//        List<String> optGrupos = Arrays.asList("grupo1@consumidor.com", "grupo1@tecnico.com","grupo1@productor.com","grupo1@representante.com",
//        		"grupo2@consumidor.com", "grupo2@tecnico.com","grupo2@productor.com","grupo2@representante.com",
//        		"grupo3@consumidor.com", "grupo3@tecnico.com","grupo3@productor.com","grupo3@representante.com",
//        		"grupo4@consumidor.com", "grupo4@tecnico.com","grupo4@productor.com","grupo4@representante.com",
//        		"grupo5@consumidor.com", "grupo5@tecnico.com","grupo5@productor.com","grupo5@representante.com",
//        		"grupo6@consumidor.com", "grupo6@tecnico.com","grupo6@productor.com","grupo6@representante.com",
//        		"grupo7@consumidor.com", "grupo7@tecnico.com","grupo7@productor.com","grupo7@representante.com",
//        		"grupo8@consumidor.com", "grupo8@tecnico.com","grupo8@productor.com","grupo8@representante.com");
		
//		int[] grupo = {1};
//		int[] mails = {0};
//        optGrupos.stream().forEach( userList-> {
//        	Optional<Usuario> optUsuario = this.usuarioRepository.findByEmail(userList);
//    		Usuario usuario= new Usuario();
//        	if (!optUsuario.isPresent()) {
//        		usuario.setCelular("2210000000");
//        		usuario.setEstado(true);
//        		usuario.setEmail(userList);
//        		usuario.setPassword(encoder.encode("grupo"+ grupo[0]));
//        		
//        		if (userList.contains("consumidor")) {
//        			usuario.setPosicion(optConsumidor.get());
//        			usuario.setNombre("Grupo " + grupo[0] + " Consumidor");
//        		} else if (userList.contains("tecnico")) {
//        			usuario.setPosicion(optEquipoTecnico.get());
//        			usuario.setNombre("Grupo " + grupo[0]  + " Equipo Técnico");
//        		} else if (userList.contains("productor")) {
//        			usuario.setPosicion(optProductor.get());
//        			usuario.setNombre("Grupo " + grupo[0]  + " Productor");
//        		} else if (userList.contains("representante")) {
//        			usuario.setPosicion(optRepresentante.get());
//        			usuario.setNombre("Grupo " + grupo[0]  + " Representante");
//        		}
//        		
//        		usuario.setOrganizacion(" ");
//        		Set<Rol> roles = new HashSet<>();
//    			roles.add(optRolUser.get());
//    			usuario.setRoles(roles);
//    			usuario.setFechaCreacion(OffsetDateTime.now());
//    			usuario.setFechaActualizacion(OffsetDateTime.now());
//    			this.usuarioRepository.save(usuario);
//        	}
//            mails[0] = mails[0] + 1;
//			if (mails[0] == 4) {
//				grupo[0] = grupo[0] + 1;
//				mails[0] = 0;
//			}
//        });
        
        // CREACION DE PRINCIPIOS
        
        Optional<PrincipioAgroecologico> optPrincipio1 = this.principioAgroecologicoRepository.findByNombre("Fortalecimiento de la nutrición, de la estructura y vida del suelo");
        Optional<PrincipioAgroecologico> optPrincipio2 = this.principioAgroecologicoRepository.findByNombre("Favorecer las capacidades de organización colectiva para la autoproducción y acceso en insumos (biopreparados)");
        Optional<PrincipioAgroecologico> optPrincipio3 = this.principioAgroecologicoRepository.findByNombre("Mejorar la biodiversidad");
        Optional<PrincipioAgroecologico> optPrincipio4 = this.principioAgroecologicoRepository.findByNombre("Favorecer las capacidades de organización colectiva para la autoproducción y acceso en insumos (semillas)");
       
        PrincipioAgroecologico principio1 = new PrincipioAgroecologico();
        principio1.setNombre("Fortalecimiento de la nutrición, de la estructura y vida del suelo");
        principio1.setHabilitado(true);
        if (!optPrincipio1.isPresent()) {
            this.principioAgroecologicoRepository.save(principio1);
        }
        PrincipioAgroecologico principio2 = new PrincipioAgroecologico();
        principio2.setNombre("Favorecer las capacidades de organización colectiva para la autoproducción y acceso en insumos (biopreparados)");
        principio2.setHabilitado(true); 
		if (!optPrincipio2.isPresent()) {
	        this.principioAgroecologicoRepository.save(principio2);
        }
        PrincipioAgroecologico principio3 = new PrincipioAgroecologico();
        principio3.setNombre("Mejorar la biodiversidad");
        principio3.setHabilitado(true);
		if (!optPrincipio3.isPresent()) {
	        this.principioAgroecologicoRepository.save(principio3);
		}
        PrincipioAgroecologico principio4 = new PrincipioAgroecologico();
        principio4.setNombre("Favorecer las capacidades de organización colectiva para la autoproducción y acceso en insumos (semillas)");
        principio4.setHabilitado(true);
		if (!optPrincipio4.isPresent()) {
	        this.principioAgroecologicoRepository.save(principio4);
		}
		
		// CREACION DE ESTRATEGIAS
		
		Optional<Parametro> optParametro1 = this.parametroRepository.findByNombreAndPrincipioAgroecologico("Abono verde", optPrincipio1.isPresent() ? optPrincipio1.get() : principio1);
		Optional<Parametro> optParametro2 = this.parametroRepository.findByNombreAndPrincipioAgroecologico("Cobertura Vegetal",optPrincipio1.isPresent() ? optPrincipio1.get() : principio1);
		Optional<Parametro> optParametro3 = this.parametroRepository.findByNombreAndPrincipioAgroecologico("Rotaciones",optPrincipio1.isPresent() ? optPrincipio1.get() : principio1);
		Optional<Parametro> optParametro4 = this.parametroRepository.findByNombreAndPrincipioAgroecologico("Barreras",optPrincipio1.isPresent() ? optPrincipio1.get() : principio1);
		
		Parametro parametro1 = new Parametro();
		if (!optParametro1.isPresent()) {
			parametro1.setNombre("Abono verde");
			parametro1.setHabilitado(true);
			parametro1.setPrincipioAgroecologico(optPrincipio1.isPresent() ? optPrincipio1.get() : principio1);
			parametro1.setSituacionEsperable(" ");
			this.parametroRepository.save(parametro1);
		}
		Parametro parametro2 = new Parametro();
		if (!optParametro2.isPresent()) {
			parametro2.setNombre("Cobertura Vegetal");
			parametro2.setHabilitado(true);
			parametro2.setPrincipioAgroecologico(optPrincipio1.isPresent() ? optPrincipio1.get() : principio1);	
			parametro2.setSituacionEsperable(" ");
			this.parametroRepository.save(parametro2);
		}
		Parametro parametro3 = new Parametro();
		if (!optParametro3.isPresent()) {
			parametro3.setNombre("Rotaciones");
			parametro3.setHabilitado(true);
			parametro3.setPrincipioAgroecologico(optPrincipio1.isPresent() ? optPrincipio1.get() : principio1);
			parametro3.setSituacionEsperable(" ");
			this.parametroRepository.save(parametro3);
		}
		Parametro parametro4 = new Parametro();
		if (!optParametro4.isPresent()) {
			parametro4.setNombre("Barreras");
			parametro4.setHabilitado(true);
			parametro4.setPrincipioAgroecologico(optPrincipio1.isPresent() ? optPrincipio1.get() : principio1);
			parametro4.setSituacionEsperable(" ");
			this.parametroRepository.save(parametro4);
		}
        
		// Creación de quintas
        
        Quinta quinta1 = new Quinta();
        quinta1.setOrganizacion("Manos de la Tierra");
        quinta1.setNombreProductor("Martina");
        quinta1.setDireccion("137 y 610");
        quinta1.setSelloGarantia("Si");
        quinta1.setSuperficieTotalCampo(1D);
        quinta1.setSuperficieTotalInvernaculo(1D);
        quinta1.setSuperficieAgroecologiaCampo(1D);
        quinta1.setSuperficieAgroecologiaInvernaculo(1D);
        quinta1.setComentarios(" ");
        quinta1.setFechaCreacion(OffsetDateTime.now());
        quinta1.setFechaActualizacion(OffsetDateTime.now());
        quinta1.setUsuarioOperacion("Backend Runner");
        
        Quinta quinta2 = new Quinta();
        quinta2.setOrganizacion("Manos de la Tierra");
        quinta2.setNombreProductor("Antonia");
        quinta2.setDireccion("137 y 610");
        quinta2.setSelloGarantia("Si");
        quinta2.setSuperficieTotalCampo(1D);
        quinta2.setSuperficieTotalInvernaculo(1D);
        quinta2.setSuperficieAgroecologiaCampo(1D);
        quinta2.setSuperficieAgroecologiaInvernaculo(1D);
        quinta2.setComentarios(" ");
        quinta2.setFechaCreacion(OffsetDateTime.now());
        quinta2.setFechaActualizacion(OffsetDateTime.now());
        quinta2.setUsuarioOperacion("Backend Runner");
        quinta2.setVisitas(Collections.emptyList());
        
        Quinta quinta3 = new Quinta();
        quinta3.setOrganizacion("Manos de la Tierra");
        quinta3.setNombreProductor("Nataly");
        quinta3.setDireccion("137 y 610");
        quinta3.setSelloGarantia("Si");
        quinta3.setSuperficieTotalCampo(1D);
        quinta3.setSuperficieTotalInvernaculo(1D);
        quinta3.setSuperficieAgroecologiaCampo(1D);
        quinta3.setSuperficieAgroecologiaInvernaculo(1D);
        quinta3.setComentarios(" ");
        quinta3.setFechaCreacion(OffsetDateTime.now());
        quinta3.setFechaActualizacion(OffsetDateTime.now());
        quinta3.setUsuarioOperacion("Backend Runner");
        quinta3.setVisitas(Collections.emptyList());
        
        Quinta quinta4 = new Quinta();
        quinta4.setOrganizacion("Manos de la Tierra");
        quinta4.setNombreProductor("Yenni");
        quinta4.setDireccion("137 y 630");
        quinta4.setSelloGarantia("Suspendido");
        quinta4.setSuperficieTotalCampo(1D);
        quinta4.setSuperficieTotalInvernaculo(1D);
        quinta4.setSuperficieAgroecologiaCampo(1D);
        quinta4.setSuperficieAgroecologiaInvernaculo(1D);
        quinta4.setComentarios(" ");
        quinta4.setFechaCreacion(OffsetDateTime.now());
        quinta4.setFechaActualizacion(OffsetDateTime.now());
        quinta4.setUsuarioOperacion("Backend Runner");
        quinta4.setVisitas(Collections.emptyList());
        
        Quinta quinta5 = new Quinta();
        quinta5.setOrganizacion("Federación Rural");
        quinta5.setNombreProductor("Sandra");
        quinta5.setDireccion("532y 187");
        quinta5.setSelloGarantia("Si");
        quinta5.setSuperficieTotalCampo(1D);
        quinta5.setSuperficieTotalInvernaculo(1D);
        quinta5.setSuperficieAgroecologiaCampo(1D);
        quinta5.setSuperficieAgroecologiaInvernaculo(1D);
        quinta5.setComentarios(" ");
        quinta5.setFechaCreacion(OffsetDateTime.now());
        quinta5.setFechaActualizacion(OffsetDateTime.now());
        quinta5.setUsuarioOperacion("Backend Runner");
        quinta5.setVisitas(Collections.emptyList());
        
        Quinta quinta6 = new Quinta();
        quinta6.setOrganizacion("Federación Rural");
        quinta6.setNombreProductor("Sheny");
        quinta6.setDireccion("532y 187");
        quinta6.setSelloGarantia("Si");
        quinta6.setSuperficieTotalCampo(1D);
        quinta6.setSuperficieTotalInvernaculo(1D);
        quinta6.setSuperficieAgroecologiaCampo(1D);
        quinta6.setSuperficieAgroecologiaInvernaculo(1D);
        quinta6.setComentarios(" ");
        quinta6.setFechaCreacion(OffsetDateTime.now());
        quinta6.setFechaActualizacion(OffsetDateTime.now());
        quinta6.setUsuarioOperacion("Backend Runner");
        quinta6.setVisitas(Collections.emptyList());
        
        Quinta quinta7 = new Quinta();
        quinta7.setOrganizacion("Federación Rural");
        quinta7.setNombreProductor("Wildo");
        quinta7.setDireccion("520 y 215");
        quinta7.setSelloGarantia("Si");
        quinta7.setSuperficieTotalCampo(1D);
        quinta7.setSuperficieTotalInvernaculo(1D);
        quinta7.setSuperficieAgroecologiaCampo(1D);
        quinta7.setSuperficieAgroecologiaInvernaculo(1D);
        quinta7.setComentarios(" ");
        quinta7.setFechaCreacion(OffsetDateTime.now());
        quinta7.setFechaActualizacion(OffsetDateTime.now());
        quinta7.setUsuarioOperacion("Backend Runner");
        quinta7.setVisitas(Collections.emptyList());
        
        Quinta quinta8 = new Quinta();
        quinta8.setOrganizacion("Federación Rural");
        quinta8.setNombreProductor("Erwin");
        quinta8.setDireccion("520 y 223");
        quinta8.setSelloGarantia("Si");
        quinta8.setSuperficieTotalCampo(1D);
        quinta8.setSuperficieTotalInvernaculo(1D);
        quinta8.setSuperficieAgroecologiaCampo(1D);
        quinta8.setSuperficieAgroecologiaInvernaculo(1D);
        quinta8.setComentarios(" ");
        quinta8.setFechaCreacion(OffsetDateTime.now());
        quinta8.setFechaActualizacion(OffsetDateTime.now());
        quinta8.setUsuarioOperacion("Backend Runner");
        quinta8.setVisitas(Collections.emptyList());
        
        this.quintaRepository.saveAll(Arrays.asList(quinta1,quinta2,quinta3,quinta4,quinta5,quinta6,quinta7,quinta8));
        

        // CREAMOS UNA VISITA POR CADA QUINTA
        // VISITA QUINTA 1
//        Visita visita1 = new Visita();
//    	Optional<Usuario> optConsumidorGrupo1 = this.usuarioRepository.findByEmail("grupo1@consumidor.com");
//    	Optional<Usuario> optTecnicoGrupo1 = this.usuarioRepository.findByEmail("grupo1@tecnico.com");
//    	Optional<Usuario> optRepresentanteGrupo1 = this.usuarioRepository.findByEmail("grupo1@representante.com");
//    	Optional<Usuario> optProductorGrupo1 = this.usuarioRepository.findByEmail("grupo1@productor.com");
//        visita1.setIntegrantes(Arrays.asList(
//        		optConsumidorGrupo1.get(),optTecnicoGrupo1.get(),optRepresentanteGrupo1.get(),optProductorGrupo1.get()
//		));
//        visita1.setFechaCreacion(OffsetDateTime.now());
//        visita1.setFechaActualizacion(OffsetDateTime.now());
//        visita1.setFechaVisita(OffsetDateTime.now());
//        visita1.setUsuarioOperacion("Backend runner");
//        visita1.setQuinta(quinta1);
//        visita1.setEstado(EstadoVisita.ABIERTA);
//        visita1.setImagenes(Collections.emptyList());
//        
//        VisitaParametro visitaParametro1 = new VisitaParametro();
//        visitaParametro1.setParametro(optParametro1.isPresent() ? optParametro1.get() : parametro1);
//        visitaParametro1.setVisita(visita1);
//        visitaParametro1.setNombre(optParametro1.isPresent() ? optParametro1.get().getNombre() : parametro1.getNombre());
//        
//        VisitaParametro visitaParametro2 = new VisitaParametro();
//        visitaParametro2.setParametro(optParametro2.isPresent() ? optParametro2.get() : parametro2);
//        visitaParametro2.setVisita(visita1);
//        visitaParametro2.setNombre(optParametro2.isPresent() ? optParametro2.get().getNombre() : parametro2.getNombre());
//        
//        VisitaParametro visitaParametro3 = new VisitaParametro();
//        visitaParametro3.setParametro(optParametro3.isPresent() ? optParametro3.get() : parametro3);
//        visitaParametro3.setVisita(visita1);
//        visitaParametro3.setNombre(optParametro3.isPresent() ? optParametro3.get().getNombre() : parametro3.getNombre());
//        
//        VisitaParametro visitaParametro4 = new VisitaParametro();
//        visitaParametro4.setParametro(optParametro4.isPresent() ? optParametro4.get() : parametro4);
//        visitaParametro4.setVisita(visita1);
//        visitaParametro4.setNombre(optParametro4.isPresent() ? optParametro4.get().getNombre() : parametro4.getNombre());
//        
//        visita1.setParametros(Arrays.asList(visitaParametro1, visitaParametro2, visitaParametro3, visitaParametro4));
//        
//        optConsumidorGrupo1.get().getVisitas().add(visita1);
//        optProductorGrupo1.get().getVisitas().add(visita1);
//        optTecnicoGrupo1.get().getVisitas().add(visita1);
//        optRepresentanteGrupo1.get().getVisitas().add(visita1);
//      
//        this.visitaRepository.save(visita1);
//        this.usuarioRepository.saveAll(Arrays.asList(optConsumidorGrupo1.get(), optProductorGrupo1.get(),optTecnicoGrupo1.get(), optRepresentanteGrupo1.get()));
//        
//        
        // VISITA QUINTA 2
//        Visita visita2 = new Visita();
//    	Optional<Usuario> optConsumidorGrupo2 = this.usuarioRepository.findByEmail("grupo2@consumidor.com");
//    	Optional<Usuario> optTecnicoGrupo2 = this.usuarioRepository.findByEmail("grupo2@tecnico.com");
//    	Optional<Usuario> optRepresentanteGrupo2 = this.usuarioRepository.findByEmail("grupo2@representante.com");
//    	Optional<Usuario> optProductorGrupo2 = this.usuarioRepository.findByEmail("grupo2@productor.com");
//    	visita2.setIntegrantes(Arrays.asList(
//        		optConsumidorGrupo2.get(),optTecnicoGrupo2.get(),optRepresentanteGrupo2.get(),optProductorGrupo2.get()
//		));
//    	visita2.setFechaCreacion(OffsetDateTime.now());
//    	visita2.setFechaActualizacion(OffsetDateTime.now());
//    	visita2.setFechaVisita(OffsetDateTime.now());
//    	visita2.setUsuarioOperacion("Backend runner");
//    	visita2.setQuinta(quinta2);
//    	visita2.setEstado(EstadoVisita.ABIERTA);
//    	visita2.setImagenes(Collections.emptyList());
//        
//        VisitaParametro visitaParametro5 = new VisitaParametro();
//        visitaParametro5.setParametro(optParametro1.isPresent() ? optParametro1.get() : parametro1);
//        visitaParametro5.setVisita(visita2);
//        visitaParametro5.setNombre(optParametro1.isPresent() ? optParametro1.get().getNombre() : parametro1.getNombre());
//        
//        VisitaParametro visitaParametro6 = new VisitaParametro();
//        visitaParametro6.setParametro(optParametro2.isPresent() ? optParametro2.get() : parametro2);
//        visitaParametro6.setVisita(visita2);
//        visitaParametro6.setNombre(optParametro2.isPresent() ? optParametro2.get().getNombre() : parametro2.getNombre());
//        
//        VisitaParametro visitaParametro7 = new VisitaParametro();
//        visitaParametro7.setParametro(optParametro3.isPresent() ? optParametro3.get() : parametro3);
//        visitaParametro7.setVisita(visita2);
//        visitaParametro7.setNombre(optParametro3.isPresent() ? optParametro3.get().getNombre() : parametro3.getNombre());
//        
//        VisitaParametro visitaParametro8 = new VisitaParametro();
//        visitaParametro8.setParametro(optParametro4.isPresent() ? optParametro4.get() : parametro4);
//        visitaParametro8.setVisita(visita2);
//        visitaParametro8.setNombre(optParametro4.isPresent() ? optParametro4.get().getNombre() : parametro4.getNombre());
//        
//        visita2.setParametros(Arrays.asList(visitaParametro5, visitaParametro6, visitaParametro7, visitaParametro8));
//        
//        optConsumidorGrupo2.get().getVisitas().add(visita2);
//        optProductorGrupo2.get().getVisitas().add(visita2);
//        optTecnicoGrupo2.get().getVisitas().add(visita2);
//        optRepresentanteGrupo2.get().getVisitas().add(visita2);
//      
//        this.visitaRepository.save(visita2);
//        this.usuarioRepository.saveAll(Arrays.asList(optConsumidorGrupo2.get(), optProductorGrupo2.get(),optTecnicoGrupo2.get(), optRepresentanteGrupo2.get()));
//        
//        
//        // VISITA QUINTA 3
//        Visita visita3 = new Visita();
//    	Optional<Usuario> optConsumidorGrupo3 = this.usuarioRepository.findByEmail("grupo3@consumidor.com");
//    	Optional<Usuario> optTecnicoGrupo3 = this.usuarioRepository.findByEmail("grupo3@tecnico.com");
//    	Optional<Usuario> optRepresentanteGrupo3 = this.usuarioRepository.findByEmail("grupo3@representante.com");
//    	Optional<Usuario> optProductorGrupo3 = this.usuarioRepository.findByEmail("grupo3@productor.com");
//    	visita3.setIntegrantes(Arrays.asList(
//        		optConsumidorGrupo3.get(),optTecnicoGrupo3.get(),optRepresentanteGrupo3.get(),optProductorGrupo3.get()
//		));
//    	visita3.setFechaCreacion(OffsetDateTime.now());
//    	visita3.setFechaActualizacion(OffsetDateTime.now());
//    	visita3.setFechaVisita(OffsetDateTime.now());
//    	visita3.setUsuarioOperacion("Backend runner");
//    	visita3.setQuinta(quinta3);
//    	visita3.setEstado(EstadoVisita.ABIERTA);
//    	visita3.setImagenes(Collections.emptyList());
//        
//        VisitaParametro visitaParametro9 = new VisitaParametro();
//        visitaParametro9.setParametro(optParametro1.isPresent() ? optParametro1.get() : parametro1);
//        visitaParametro9.setVisita(visita3);
//        visitaParametro9.setNombre(optParametro1.isPresent() ? optParametro1.get().getNombre() : parametro1.getNombre());
//        
//        VisitaParametro visitaParametro10 = new VisitaParametro();
//        visitaParametro10.setParametro(optParametro2.isPresent() ? optParametro2.get() : parametro2);
//        visitaParametro10.setVisita(visita3);
//        visitaParametro10.setNombre(optParametro2.isPresent() ? optParametro2.get().getNombre() : parametro2.getNombre());
//        
//        VisitaParametro visitaParametro11 = new VisitaParametro();
//        visitaParametro11.setParametro(optParametro3.isPresent() ? optParametro3.get() : parametro3);
//        visitaParametro11.setVisita(visita3);
//        visitaParametro11.setNombre(optParametro3.isPresent() ? optParametro3.get().getNombre() : parametro3.getNombre());
//        
//        VisitaParametro visitaParametro12 = new VisitaParametro();
//        visitaParametro12.setParametro(optParametro4.isPresent() ? optParametro4.get() : parametro4);
//        visitaParametro12.setVisita(visita3);
//        visitaParametro12.setNombre(optParametro4.isPresent() ? optParametro4.get().getNombre() : parametro4.getNombre());
//        
//        visita3.setParametros(Arrays.asList(visitaParametro9, visitaParametro10, visitaParametro11, visitaParametro12));
//        
//        optConsumidorGrupo3.get().getVisitas().add(visita3);
//        optProductorGrupo3.get().getVisitas().add(visita3);
//        optTecnicoGrupo3.get().getVisitas().add(visita3);
//        optRepresentanteGrupo3.get().getVisitas().add(visita3);
//      
//        this.visitaRepository.save(visita3);
//        this.usuarioRepository.saveAll(Arrays.asList(optConsumidorGrupo3.get(), optProductorGrupo3.get(),optTecnicoGrupo3.get(), optRepresentanteGrupo3.get()));
//        
        
        // VISITA QUINTA 4
//        Visita visita4 = new Visita();
//    	Optional<Usuario> optConsumidorGrupo4 = this.usuarioRepository.findByEmail("grupo4@consumidor.com");
//    	Optional<Usuario> optTecnicoGrupo4 = this.usuarioRepository.findByEmail("grupo4@tecnico.com");
//    	Optional<Usuario> optRepresentanteGrupo4 = this.usuarioRepository.findByEmail("grupo4@representante.com");
//    	Optional<Usuario> optProductorGrupo4 = this.usuarioRepository.findByEmail("grupo4@productor.com");
//    	visita4.setIntegrantes(Arrays.asList(
//        		optConsumidorGrupo4.get(),optTecnicoGrupo4.get(),optRepresentanteGrupo4.get(),optProductorGrupo4.get()
//		));
//    	visita4.setFechaCreacion(OffsetDateTime.now());
//    	visita4.setFechaActualizacion(OffsetDateTime.now());
//    	visita4.setFechaVisita(OffsetDateTime.now());
//    	visita4.setUsuarioOperacion("Backend runner");
//    	visita4.setQuinta(quinta4);
//    	visita4.setEstado(EstadoVisita.ABIERTA);
//    	visita4.setImagenes(Collections.emptyList());
//        
//        VisitaParametro visitaParametro13 = new VisitaParametro();
//        visitaParametro13.setParametro(optParametro1.isPresent() ? optParametro1.get() : parametro1);
//        visitaParametro13.setVisita(visita4);
//        visitaParametro13.setNombre(optParametro1.isPresent() ? optParametro1.get().getNombre() : parametro1.getNombre());
//        
//        VisitaParametro visitaParametro14 = new VisitaParametro();
//        visitaParametro14.setParametro(optParametro2.isPresent() ? optParametro2.get() : parametro2);
//        visitaParametro14.setVisita(visita4);
//        visitaParametro14.setNombre(optParametro2.isPresent() ? optParametro2.get().getNombre() : parametro2.getNombre());
//        
//        VisitaParametro visitaParametro15 = new VisitaParametro();
//        visitaParametro15.setParametro(optParametro3.isPresent() ? optParametro3.get() : parametro3);
//        visitaParametro15.setVisita(visita4);
//        visitaParametro15.setNombre(optParametro3.isPresent() ? optParametro3.get().getNombre() : parametro3.getNombre());
//        
//        VisitaParametro visitaParametro16 = new VisitaParametro();
//        visitaParametro16.setParametro(optParametro4.isPresent() ? optParametro4.get() : parametro4);
//        visitaParametro16.setVisita(visita4);
//        visitaParametro16.setNombre(optParametro4.isPresent() ? optParametro4.get().getNombre() : parametro4.getNombre());
//        
//        visita4.setParametros(Arrays.asList(visitaParametro13, visitaParametro14, visitaParametro15, visitaParametro16));
//        
//        optConsumidorGrupo4.get().getVisitas().add(visita4);
//        optProductorGrupo4.get().getVisitas().add(visita4);
//        optTecnicoGrupo4.get().getVisitas().add(visita4);
//        optRepresentanteGrupo4.get().getVisitas().add(visita4);
//      
//        this.visitaRepository.save(visita4);
//        this.usuarioRepository.saveAll(Arrays.asList(optConsumidorGrupo4.get(), optProductorGrupo4.get(),optTecnicoGrupo4.get(), optRepresentanteGrupo4.get()));
//        
        // VISITA QUINTA 5
//        Visita visita5 = new Visita();
//    	Optional<Usuario> optConsumidorGrupo5 = this.usuarioRepository.findByEmail("grupo5@consumidor.com");
//    	Optional<Usuario> optTecnicoGrupo5 = this.usuarioRepository.findByEmail("grupo5@tecnico.com");
//    	Optional<Usuario> optRepresentanteGrupo5 = this.usuarioRepository.findByEmail("grupo5@representante.com");
//    	Optional<Usuario> optProductorGrupo5 = this.usuarioRepository.findByEmail("grupo5@productor.com");
//    	visita5.setIntegrantes(Arrays.asList(
//        		optConsumidorGrupo5.get(),optTecnicoGrupo5.get(),optRepresentanteGrupo5.get(),optProductorGrupo5.get()
//		));
//    	visita5.setFechaCreacion(OffsetDateTime.now());
//    	visita5.setFechaActualizacion(OffsetDateTime.now());
//    	visita5.setFechaVisita(OffsetDateTime.now());
//    	visita5.setUsuarioOperacion("Backend runner");
//    	visita5.setQuinta(quinta5);
//    	visita5.setEstado(EstadoVisita.ABIERTA);
//    	visita5.setImagenes(Collections.emptyList());
//        
//        VisitaParametro visitaParametro17 = new VisitaParametro();
//        visitaParametro17.setParametro(optParametro1.isPresent() ? optParametro1.get() : parametro1);
//        visitaParametro17.setVisita(visita5);
//        visitaParametro17.setNombre(optParametro1.isPresent() ? optParametro1.get().getNombre() : parametro1.getNombre());
//        
//        VisitaParametro visitaParametro18 = new VisitaParametro();
//        visitaParametro18.setParametro(optParametro2.isPresent() ? optParametro2.get() : parametro2);
//        visitaParametro18.setVisita(visita5);
//        visitaParametro18.setNombre(optParametro2.isPresent() ? optParametro2.get().getNombre() : parametro2.getNombre());
//        
//        VisitaParametro visitaParametro19 = new VisitaParametro();
//        visitaParametro19.setParametro(optParametro3.isPresent() ? optParametro3.get() : parametro3);
//        visitaParametro19.setVisita(visita5);
//        visitaParametro19.setNombre(optParametro3.isPresent() ? optParametro3.get().getNombre() : parametro3.getNombre());
//        
//        VisitaParametro visitaParametro20 = new VisitaParametro();
//        visitaParametro20.setParametro(optParametro4.isPresent() ? optParametro4.get() : parametro4);
//        visitaParametro20.setVisita(visita5);
//        visitaParametro20.setNombre(optParametro4.isPresent() ? optParametro4.get().getNombre() : parametro4.getNombre());
//        
//        visita5.setParametros(Arrays.asList(visitaParametro17, visitaParametro18, visitaParametro19, visitaParametro20));
//        
//        optConsumidorGrupo5.get().getVisitas().add(visita5);
//        optProductorGrupo5.get().getVisitas().add(visita5);
//        optTecnicoGrupo5.get().getVisitas().add(visita5);
//        optRepresentanteGrupo5.get().getVisitas().add(visita5);
//      
//        this.visitaRepository.save(visita5);
//        this.usuarioRepository.saveAll(Arrays.asList(optConsumidorGrupo5.get(), optProductorGrupo5.get(),optTecnicoGrupo5.get(), optRepresentanteGrupo5.get()));
//        
        // VISITA QUINTA 6
//        Visita visita6 = new Visita();
//    	Optional<Usuario> optConsumidorGrupo6 = this.usuarioRepository.findByEmail("grupo6@consumidor.com");
//    	Optional<Usuario> optTecnicoGrupo6 = this.usuarioRepository.findByEmail("grupo6@tecnico.com");
//    	Optional<Usuario> optRepresentanteGrupo6 = this.usuarioRepository.findByEmail("grupo6@representante.com");
//    	Optional<Usuario> optProductorGrupo6 = this.usuarioRepository.findByEmail("grupo6@productor.com");
//    	visita6.setIntegrantes(Arrays.asList(
//        		optConsumidorGrupo6.get(),optTecnicoGrupo6.get(),optRepresentanteGrupo6.get(),optProductorGrupo6.get()
//		));
//    	visita6.setFechaCreacion(OffsetDateTime.now());
//    	visita6.setFechaActualizacion(OffsetDateTime.now());
//    	visita6.setFechaVisita(OffsetDateTime.now());
//    	visita6.setUsuarioOperacion("Backend runner");
//    	visita6.setQuinta(quinta6);
//    	visita6.setEstado(EstadoVisita.ABIERTA);
//    	visita6.setImagenes(Collections.emptyList());
//        
//        VisitaParametro visitaParametro21 = new VisitaParametro();
//        visitaParametro21.setParametro(optParametro1.isPresent() ? optParametro1.get() : parametro1);
//        visitaParametro21.setVisita(visita6);
//        visitaParametro21.setNombre(optParametro1.isPresent() ? optParametro1.get().getNombre() : parametro1.getNombre());
//        
//        VisitaParametro visitaParametro22 = new VisitaParametro();
//        visitaParametro22.setParametro(optParametro2.isPresent() ? optParametro2.get() : parametro2);
//        visitaParametro22.setVisita(visita6);
//        visitaParametro22.setNombre(optParametro2.isPresent() ? optParametro2.get().getNombre() : parametro2.getNombre());
//        
//        VisitaParametro visitaParametro23 = new VisitaParametro();
//        visitaParametro23.setParametro(optParametro3.isPresent() ? optParametro3.get() : parametro3);
//        visitaParametro23.setVisita(visita6);
//        visitaParametro23.setNombre(optParametro3.isPresent() ? optParametro3.get().getNombre() : parametro3.getNombre());
//        
//        VisitaParametro visitaParametro24 = new VisitaParametro();
//        visitaParametro24.setParametro(optParametro4.isPresent() ? optParametro4.get() : parametro4);
//        visitaParametro24.setVisita(visita6);
//        visitaParametro24.setNombre(optParametro4.isPresent() ? optParametro4.get().getNombre() : parametro4.getNombre());
//        
//        visita6.setParametros(Arrays.asList(visitaParametro21, visitaParametro22, visitaParametro23, visitaParametro24));
//        
//        optConsumidorGrupo6.get().getVisitas().add(visita6);
//        optProductorGrupo6.get().getVisitas().add(visita6);
//        optTecnicoGrupo6.get().getVisitas().add(visita6);
//        optRepresentanteGrupo6.get().getVisitas().add(visita6);
//      
//        this.visitaRepository.save(visita6);
//        this.usuarioRepository.saveAll(Arrays.asList(optConsumidorGrupo6.get(), optProductorGrupo6.get(),optTecnicoGrupo6.get(), optRepresentanteGrupo6.get()));
        
        // VISITA QUINTA 7
//        Visita visita7 = new Visita();
//    	Optional<Usuario> optConsumidorGrupo7 = this.usuarioRepository.findByEmail("grupo7@consumidor.com");
//    	Optional<Usuario> optTecnicoGrupo7 = this.usuarioRepository.findByEmail("grupo7@tecnico.com");
//    	Optional<Usuario> optRepresentanteGrupo7 = this.usuarioRepository.findByEmail("grupo7@representante.com");
//    	Optional<Usuario> optProductorGrupo7 = this.usuarioRepository.findByEmail("grupo7@productor.com");
//    	visita7.setIntegrantes(Arrays.asList(
//        		optConsumidorGrupo7.get(),optTecnicoGrupo7.get(),optRepresentanteGrupo7.get(),optProductorGrupo7.get()
//		));
//    	visita7.setFechaCreacion(OffsetDateTime.now());
//    	visita7.setFechaActualizacion(OffsetDateTime.now());
//    	visita7.setFechaVisita(OffsetDateTime.now());
//    	visita7.setUsuarioOperacion("Backend runner");
//    	visita7.setQuinta(quinta7);
//    	visita7.setEstado(EstadoVisita.ABIERTA);
//    	visita7.setImagenes(Collections.emptyList());
//        
//        VisitaParametro visitaParametro25 = new VisitaParametro();
//        visitaParametro25.setParametro(optParametro1.isPresent() ? optParametro1.get() : parametro1);
//        visitaParametro25.setVisita(visita7);
//        visitaParametro25.setNombre(optParametro1.isPresent() ? optParametro1.get().getNombre() : parametro1.getNombre());
//        
//        VisitaParametro visitaParametro26 = new VisitaParametro();
//        visitaParametro26.setParametro(optParametro2.isPresent() ? optParametro2.get() : parametro2);
//        visitaParametro26.setVisita(visita7);
//        visitaParametro26.setNombre(optParametro2.isPresent() ? optParametro2.get().getNombre() : parametro2.getNombre());
//        
//        VisitaParametro visitaParametro27 = new VisitaParametro();
//        visitaParametro27.setParametro(optParametro3.isPresent() ? optParametro3.get() : parametro3);
//        visitaParametro27.setVisita(visita7);
//        visitaParametro27.setNombre(optParametro3.isPresent() ? optParametro3.get().getNombre() : parametro3.getNombre());
//        
//        VisitaParametro visitaParametro28 = new VisitaParametro();
//        visitaParametro28.setParametro(optParametro4.isPresent() ? optParametro4.get() : parametro4);
//        visitaParametro28.setVisita(visita7);
//        visitaParametro28.setNombre(optParametro4.isPresent() ? optParametro4.get().getNombre() : parametro4.getNombre());
//        
//        visita7.setParametros(Arrays.asList(visitaParametro25, visitaParametro26, visitaParametro27, visitaParametro28));
//        
//        optConsumidorGrupo7.get().getVisitas().add(visita7);
//        optProductorGrupo7.get().getVisitas().add(visita7);
//        optTecnicoGrupo7.get().getVisitas().add(visita7);
//        optRepresentanteGrupo7.get().getVisitas().add(visita7);
//      
//        this.visitaRepository.save(visita7);
//        this.usuarioRepository.saveAll(Arrays.asList(optConsumidorGrupo7.get(), optProductorGrupo7.get(),optTecnicoGrupo7.get(), optRepresentanteGrupo7.get()));
//        
        // VISITA QUINTA 8
//        Visita visita8 = new Visita();
//    	Optional<Usuario> optConsumidorGrupo8 = this.usuarioRepository.findByEmail("grupo8@consumidor.com");
//    	Optional<Usuario> optTecnicoGrupo8 = this.usuarioRepository.findByEmail("grupo8@tecnico.com");
//    	Optional<Usuario> optRepresentanteGrupo8 = this.usuarioRepository.findByEmail("grupo8@representante.com");
//    	Optional<Usuario> optProductorGrupo8 = this.usuarioRepository.findByEmail("grupo8@productor.com");
//    	visita8.setIntegrantes(Arrays.asList(
//        		optConsumidorGrupo8.get(),optTecnicoGrupo8.get(),optRepresentanteGrupo8.get(),optProductorGrupo8.get()
//		));
//    	visita8.setFechaCreacion(OffsetDateTime.now());
//    	visita8.setFechaActualizacion(OffsetDateTime.now());
//    	visita8.setFechaVisita(OffsetDateTime.now());
//    	visita8.setUsuarioOperacion("Backend runner");
//    	visita8.setQuinta(quinta8);
//    	visita8.setEstado(EstadoVisita.ABIERTA);
//    	visita8.setImagenes(Collections.emptyList());
//        
//        VisitaParametro visitaParametro29 = new VisitaParametro();
//        visitaParametro29.setParametro(optParametro1.isPresent() ? optParametro1.get() : parametro1);
//        visitaParametro29.setVisita(visita8);
//        visitaParametro29.setNombre(optParametro1.isPresent() ? optParametro1.get().getNombre() : parametro1.getNombre());
//        
//        VisitaParametro visitaParametro30 = new VisitaParametro();
//        visitaParametro30.setParametro(optParametro2.isPresent() ? optParametro2.get() : parametro2);
//        visitaParametro30.setVisita(visita8);
//        visitaParametro30.setNombre(optParametro2.isPresent() ? optParametro2.get().getNombre() : parametro2.getNombre());
//        
//        VisitaParametro visitaParametro31 = new VisitaParametro();
//        visitaParametro31.setParametro(optParametro3.isPresent() ? optParametro3.get() : parametro3);
//        visitaParametro31.setVisita(visita8);
//        visitaParametro31.setNombre(optParametro3.isPresent() ? optParametro3.get().getNombre() : parametro3.getNombre());
//        
//        VisitaParametro visitaParametro32 = new VisitaParametro();
//        visitaParametro32.setParametro(optParametro4.isPresent() ? optParametro4.get() : parametro4);
//        visitaParametro32.setVisita(visita8);
//        visitaParametro32.setNombre(optParametro4.isPresent() ? optParametro4.get().getNombre() : parametro4.getNombre());
//        
//        visita8.setParametros(Arrays.asList(visitaParametro29, visitaParametro30, visitaParametro31, visitaParametro32));
//        
//        optConsumidorGrupo8.get().getVisitas().add(visita8);
//        optProductorGrupo8.get().getVisitas().add(visita8);
//        optTecnicoGrupo8.get().getVisitas().add(visita8);
//        optRepresentanteGrupo8.get().getVisitas().add(visita8);
//      
//        this.visitaRepository.save(visita8);
//        this.usuarioRepository.saveAll(Arrays.asList(optConsumidorGrupo8.get(), optProductorGrupo8.get(),optTecnicoGrupo8.get(), optRepresentanteGrupo8.get()));
//        
	}
	
	
	
	

}
