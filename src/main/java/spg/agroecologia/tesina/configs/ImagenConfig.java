package spg.agroecologia.tesina.configs;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.multipart.MultipartResolver;
import org.springframework.web.multipart.commons.CommonsMultipartResolver;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class ImagenConfig implements WebMvcConfigurer {
	
	// Tamaño máximo en bytes (20 MB)
    private static final long MAX_UPLOAD_SIZE = 20 * 1024 * 1024;
    
    // Tamaño máximo en bytes (10 MB)
    private static final long MAX_UPLOAD_SIZE_PER_FILE = 10 * 1024 * 1024;
    
    private static final String ENCODING = "UTF-8";
    
    @Bean
    public MultipartResolver multipartResolver() {
        CommonsMultipartResolver resolver = new CommonsMultipartResolver();
        resolver.setDefaultEncoding(ENCODING);
        resolver.setMaxUploadSize(MAX_UPLOAD_SIZE); 
        resolver.setMaxUploadSizePerFile(MAX_UPLOAD_SIZE_PER_FILE);
        return resolver;
    }

}
