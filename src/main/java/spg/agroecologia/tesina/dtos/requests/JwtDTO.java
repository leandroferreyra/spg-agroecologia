package spg.agroecologia.tesina.dtos.requests;

import java.util.Collection;

import org.springframework.security.core.GrantedAuthority;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class JwtDTO {
	
	private String token;
//	private String bearer = "Bearer ";
	private String usuario;
	private Collection<? extends GrantedAuthority> authorities;
	
	public JwtDTO(String token, String usuario, Collection<? extends GrantedAuthority> authorities ) {
		this.token = token;
		this.usuario = usuario;
		this.authorities = authorities;
	}

}
