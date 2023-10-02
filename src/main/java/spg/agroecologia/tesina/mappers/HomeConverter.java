package spg.agroecologia.tesina.mappers;

import java.sql.Blob;
import java.sql.SQLException;
import java.util.stream.Collectors;

import javax.sql.rowset.serial.SerialBlob;

import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import spg.agroecologia.tesina.dtos.requests.HomeDTO;
import spg.agroecologia.tesina.dtos.responses.HomeResponse;
import spg.agroecologia.tesina.dtos.responses.ImagenResponse;
import spg.agroecologia.tesina.entities.Home;

@Component
public class HomeConverter implements Converter<Home, HomeResponse>{

	@Override
	public HomeResponse convert(Home source) {
		return HomeResponse.builder()
				.id(source.getId())
				.titulo(source.getTitulo())
				.contenido(source.getContenido())
				.imagenes(source.getImagenes() != null ? source.getImagenes().stream().map(imagen -> {
					try {
						return ImagenResponse.builder().id(imagen.getId()).tipo(imagen.getType()).contenido(convertirBytesABlob(imagen.getContenido())).build();
					} catch (SQLException e) {
						e.printStackTrace();
					}
					return null;
				}).collect(Collectors.toList()) : null)
				.build();
	}
	
	private Blob convertirBytesABlob(byte[] bytes) throws SQLException {
	    return new SerialBlob(bytes);
	}
	
	public Home convertFromDTO(HomeDTO source) {
		Home home = new Home();
		home.setTitulo(source.getTitulo());
		home.setContenido(source.getContenido());
		return home;
	}


}
