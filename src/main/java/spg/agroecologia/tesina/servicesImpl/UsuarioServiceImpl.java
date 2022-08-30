package spg.agroecologia.tesina.servicesImpl;

import java.util.List;
import java.util.Optional;

import org.jasypt.util.password.BasicPasswordEncryptor;
import org.jasypt.util.password.PasswordEncryptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import spg.agroecologia.tesina.dtos.UsuarioDTO;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.mappers.UsuarioDTOtoUsuario;
import spg.agroecologia.tesina.repositories.UsuarioRepository;
import spg.agroecologia.tesina.services.UsuarioService;

@Service
public class UsuarioServiceImpl implements UsuarioService {
	
	
	private static final String ESTADO_DESHABILITADO = "0";
	private static final String ESTADO_HABILITADO = "1";
	
	
	@Autowired
	private UsuarioRepository repository;
	
	@Autowired
	private UsuarioDTOtoUsuario usuarioMapper;
	
	PasswordEncryptor encryptor = new BasicPasswordEncryptor();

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
		t.setPassword(encryptor.encryptPassword(t.getPassword()));
		return this.repository.save(this.usuarioMapper.map(t));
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
		Usuario u = this.repository.findByEmail(email);
		if (u != null) {
			return true;
		}
		return false;
	}



}
