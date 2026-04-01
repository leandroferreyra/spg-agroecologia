package spg.agroecologia.tesina.dtos.responses;

import java.util.HashSet;
import java.util.Set;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import spg.agroecologia.tesina.entities.Rol;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioResponse {
	
	
	private Long id;
	
	private String nombre;
	private String email;
	private String organizacion;
	private Boolean estado;
	private String celular;
	private PosicionResponse posicionResponse;
	private Boolean isAdmin;
	private Set<Rol> roles = new HashSet<>();
	

}
