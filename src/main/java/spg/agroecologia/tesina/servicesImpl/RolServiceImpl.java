package spg.agroecologia.tesina.servicesImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import spg.agroecologia.tesina.entities.Rol;
import spg.agroecologia.tesina.enums.RolNombre;
import spg.agroecologia.tesina.repositories.RolRepository;
import spg.agroecologia.tesina.services.RolService;

@Service
@Transactional
public class RolServiceImpl implements RolService{
	
	@Autowired
	private RolRepository rolRepository;

	@Override
	public List<Rol> getAllRoles() {
		return (List<Rol>) this.rolRepository.findAll();
	}

	@Transactional(readOnly=true)	
	@Override
	public Optional<Rol> getRolByNombre(RolNombre rolNombre) {
		return this.rolRepository.findByNombre(rolNombre);
	}

	@Transactional
	@Override
	public void save(Rol rol) {
		rolRepository.save(rol);
	}
	
	

}
