package spg.agroecologia.tesina.dtos.responses;

import java.util.List;

import org.springframework.http.HttpStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import spg.agroecologia.tesina.entities.Usuario;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class UsuarioResponse {
	
	private Boolean ok;
	private String mensaje;
	private HttpStatus status;
	private List<Usuario> usuarios;
	

}
