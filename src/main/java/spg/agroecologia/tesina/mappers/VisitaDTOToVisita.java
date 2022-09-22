package spg.agroecologia.tesina.mappers;


import java.time.OffsetDateTime;

import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import spg.agroecologia.tesina.dtos.requests.VisitaDTO;
import spg.agroecologia.tesina.entities.Visita;

@Component
public class VisitaDTOToVisita implements Converter<VisitaDTO, Visita> {

	@Override
	public Visita convert(VisitaDTO source) {
		Visita visita = new Visita();
		visita.setAbonoVerde(source.getAbonoVerde());
		visita.setBarreras(source.getBarreras());
		visita.setCoberturaVegetal(source.getCoberturaVegetal());
		visita.setCombinaciones(source.getCombinaciones());
		visita.setCorredorBiologico(source.getCorredorBiologico());
		visita.setIncorporacionAbonos(source.getIncorporacionAbonos());
		visita.setObservacionDirecta(source.getObservacionDirecta());
		visita.setRotacionBiodiversidad(source.getRotacionBiodiversidad());
		visita.setRotacionFortalecimiento(source.getRotacionFortalecimiento());
		visita.setVerdurasVariadas(source.getVerdurasVariadas());
		visita.setFechaCreacion(OffsetDateTime.now());
		return visita;
	}


}
