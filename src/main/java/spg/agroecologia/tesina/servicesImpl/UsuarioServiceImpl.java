package spg.agroecologia.tesina.servicesImpl;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import spg.agroecologia.tesina.dtos.requests.UsuarioDTO;
import spg.agroecologia.tesina.entities.Rol;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.enums.RolNombre;
import spg.agroecologia.tesina.mappers.UsuarioDTOtoUsuario;
import spg.agroecologia.tesina.repositories.UsuarioRepository;
import spg.agroecologia.tesina.services.RolService;
import spg.agroecologia.tesina.services.UsuarioService;

@Service
@Transactional
public class UsuarioServiceImpl implements UsuarioService {
	
	
	private static final String ESTADO_DESHABILITADO = "0";
	private static final String ESTADO_HABILITADO = "1";
	
	
	@Autowired
	private UsuarioRepository repository;
	
	@Autowired
	private UsuarioDTOtoUsuario usuarioMapper;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	RolService rolService;

	@Override
	public List<Usuario> getAllUsuarios() {
		return (List<Usuario>) this.repository.findAll();
	}

	@Override
	public Optional<Usuario> getUsuario(Long id ) {
		return this.repository.findById(id);
	}

	@Override
	public Usuario saveUsuario(UsuarioDTO t) {
		t.setPassword(passwordEncoder.encode(t.getPassword()));
		Set<Rol> roles = new HashSet<>();
		roles.add(rolService.getRolByNombre(RolNombre.ROLE_USER).get());
		if (t.getRoles().contains("admin")) {
			roles.add(rolService.getRolByNombre(RolNombre.ROLE_ADMIN).get());
		}
		Usuario usuario = this.usuarioMapper.map(t);
		usuario.setRoles(roles);
		return this.repository.save(usuario);
	}

	@Override
	public void deleteUsuarioByID(Long id) {
		this.repository.deleteById(id);
	}

	@Override
	public Usuario updateStatusUsuarioByID(Usuario t) {
		t.setEstado(t.getEstado().equals(ESTADO_DESHABILITADO) ? ESTADO_HABILITADO : ESTADO_DESHABILITADO);
		return this.repository.save(t);
	}

	@Override
	public Boolean existeEmailUsuario(String email) {
//		Usuario u = this.repository.findByEmail(email);
//		if (u != null) {
//			return true;
//		}
//		return false;
		return this.repository.existsByEmail(email);
	}

	@Override
	public Optional<Usuario> getUsuarioByEmail(String email) {
		return this.repository.findByEmail(email);
	}



}
