package spg.agroecologia.tesina.services;

import java.util.List;
import java.util.Optional;

import spg.agroecologia.tesina.entities.Rol;
import spg.agroecologia.tesina.enums.RolNombre;


public interface RolService {

	public List<Rol> getAllRoles();
	
	public Optional<Rol> getRolByNombre(RolNombre rolNombre);
	
	public void save(Rol rol);
		
		
}
