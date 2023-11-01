package spg.agroecologia.tesina.configs;

import static com.google.common.base.Predicates.or;
import static springfox.documentation.builders.PathSelectors.regex;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.google.common.base.Predicate;

import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.ApiKey;
import springfox.documentation.service.AuthorizationScope;
import springfox.documentation.service.Contact;
import springfox.documentation.service.SecurityReference;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spi.service.contexts.SecurityContext;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

@Configuration
@EnableSwagger2
public class SwaggerConfig {
	
	
	@Bean
	public Docket api() {
		return new Docket(DocumentationType.SWAGGER_2)
			    .securityContexts(Arrays.asList(securityContext()))
			    .securitySchemes(Arrays.asList(apiKey()))
				.select()
				.apis(RequestHandlerSelectors.basePackage("spg.agroecologia.tesina.controllers"))
				.paths(paths())
				.build()
				.apiInfo(apiInfo());
	}
	
	private Predicate<String> paths() {
		return or(regex("/usuarios/.*"), regex("/auth/.*"), regex("/quintas/.*"), regex("/visitas/.*"), regex("/estrategias/.*")
				, regex("/home/.*")
				, regex("/posiciones/.*")
				, regex("/parametros/.*")
				, regex("/imagenHome/.*")
				, regex("/imagenQuinta/.*")
				, regex("/imagenVisita/.*")
				, regex("/principios/.*"));
	}
	
	private ApiInfo apiInfo() {
		return new ApiInfo(
					"My REST API", 
					"Description API", 
					"API VERSION", 
					"Terms of service", 
					new Contact("John Doe", "url example", "email"), 
					"License of API", 
					"API License URL", 
					Collections.emptyList());
	}
	
	private ApiKey apiKey() { 
	    return new ApiKey("JWT", "Authorization", "header"); 
	}
	
	private SecurityContext securityContext() { 
	    return SecurityContext.builder().securityReferences(defaultAuth()).build(); 
	} 

	private List<SecurityReference> defaultAuth() { 
	    AuthorizationScope authorizationScope = new AuthorizationScope("global", "accessEverything"); 
	    AuthorizationScope[] authorizationScopes = new AuthorizationScope[1]; 
	    authorizationScopes[0] = authorizationScope; 
	    return Arrays.asList(new SecurityReference("JWT", authorizationScopes)); 
	}
	

}
