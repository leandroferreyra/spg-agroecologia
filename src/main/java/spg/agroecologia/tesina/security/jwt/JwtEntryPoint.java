package spg.agroecologia.tesina.security.jwt;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class JwtEntryPoint implements AuthenticationEntryPoint{

	
	@Override
	public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException exp) throws IOException, ServletException {
		log.error("Falló en el método commence");
		response.sendError(HttpServletResponse.SC_UNAUTHORIZED, exp.getMessage());
		
	}

}
