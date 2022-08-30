package spg.agroecologia.tesina.servicesImpl;

import org.jasypt.util.password.BasicPasswordEncryptor;
import org.jasypt.util.password.PasswordEncryptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.dtos.LoginDTO;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.repositories.UsuarioRepository;
import spg.agroecologia.tesina.services.LoginService;

@Slf4j
@Service
public class LoginServiceImpl implements LoginService {
	
	@Autowired
	private UsuarioRepository usuarioRepository;
	
	PasswordEncryptor encryptor = new BasicPasswordEncryptor();


	@Override
	public Boolean login(LoginDTO login) throws BadRequestExc {
		Usuario usuario = this.usuarioRepository.findByEmail(login.getEmail());
		if (usuario == null) {
			throw new BadRequestExc("No existe usuario con ese email registrado.");
		}
		Boolean coincidePassword = encryptor.checkPassword(login.getPassword(), usuario.getPassword());
		if (!coincidePassword) {
			throw new BadRequestExc("La clave ingresada para ese usuario es incorrecta.");
		}
		return true;
	}

}
