package spg.agroecologia.tesina.security.jwt;

import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.SignatureException;
import io.jsonwebtoken.UnsupportedJwtException;
import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.exceptions.TokenExpiredException;
import spg.agroecologia.tesina.security.model.UsuarioPrincipal;

@Component
@Slf4j
public class JwtProvider {
	
	@Value("${jwt.secret}")
	private String secret;
	
	@Value("${jwt.expiration}")
	private int expiration;


	public String generateToken(Authentication auth) {
		UsuarioPrincipal usuarioPrincipal = (UsuarioPrincipal) auth.getPrincipal();
		return Jwts.builder().setSubject(usuarioPrincipal.getEmail())
							 .setIssuedAt(new Date())
							 .setExpiration(new Date(new Date().getTime() + expiration * 1000))
							 .signWith(SignatureAlgorithm.HS512, secret)
							 .compact();
	}
	
	public String getUsuarioFromToken(String token) {
		return Jwts.parser().setSigningKey(secret).parseClaimsJws(token).getBody().getSubject();
	}
	
	public boolean validateToken(String token) throws TokenExpiredException {
		try {
			Jwts.parser().setSigningKey(secret).parseClaimsJws(token);
			return true;
		} catch (MalformedJwtException e) {
			log.error("Token mal formado");
		} catch (UnsupportedJwtException e) {
			log.error("Token no soportado");
		} catch (ExpiredJwtException e) {
			log.error("Token expirado");
			throw new TokenExpiredException("Token expirado");
		} catch (IllegalArgumentException e) {
			log.error("Token vacío");
		} catch (SignatureException e) {
			log.error("Token con mala firma");
		}
		return false;
	}
	
}
