package spg.agroecologia.tesina.mappers;

import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import spg.agroecologia.tesina.dtos.requests.HomeDTO;
import spg.agroecologia.tesina.dtos.responses.HomeResponse;
import spg.agroecologia.tesina.entities.Home;

@Component
public class HomeConverter implements Converter<Home, HomeResponse>{

	@Override
	public HomeResponse convert(Home source) {
		return HomeResponse.builder()
				.id(source.getId())
				.titulo(source.getTitulo())
				.contenido(source.getContenido())
				.build();
	}
	
	public Home convertFromDTO(HomeDTO source) {
		Home home = new Home();
		home.setTitulo(source.getTitulo());
		home.setContenido(source.getContenido());
		return home;
	}


}
