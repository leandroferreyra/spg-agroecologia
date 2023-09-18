package spg.agroecologia.tesina.dtos.requests;


import java.util.HashSet;
import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class UsuarioDTO {
	
	private String nombre;
	
	private String email;
	
	private String password;
	
	private String organizacion;
	
	private Integer posicion;
	
	private String celular;
	
	private Set<String> roles = new HashSet<>();
	
}