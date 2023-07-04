package spg.agroecologia.tesina.runners;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import spg.agroecologia.tesina.entities.Rol;
import spg.agroecologia.tesina.enums.RolNombre;
import spg.agroecologia.tesina.services.RolService;

@Component
public class CreateRoles implements CommandLineRunner {
	
	@Autowired
	RolService rolService;

	@Override
	public void run(String... args) throws Exception {
//		Rol rolAdmin = new Rol(RolNombre.ROLE_ADMIN);
//		Rol rolUsuario = new Rol(RolNombre.ROLE_USER);
//		rolService.save(rolAdmin);
//		rolService.save(rolUsuario);
	}
}
