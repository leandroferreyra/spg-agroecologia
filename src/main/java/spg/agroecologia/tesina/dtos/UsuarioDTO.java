package spg.agroecologia.tesina.dtos;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class UsuarioDTO {
	
	private String nombre;
	
	private String email;
	
	private String password;
	
//	private String estado;
	
}