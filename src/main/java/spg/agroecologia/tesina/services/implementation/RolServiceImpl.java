package spg.agroecologia.tesina.services.implementation;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import spg.agroecologia.tesina.entities.Rol;
import spg.agroecologia.tesina.enums.RolNombre;
import spg.agroecologia.tesina.repositories.RolRepository;
import spg.agroecologia.tesina.services.RolService;

@Service
@RequiredArgsConstructor
public class RolServiceImpl implements RolService{
	
	private final RolRepository rolRepository;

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
