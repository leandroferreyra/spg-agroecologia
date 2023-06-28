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
		// Mejora biodiversidad
//		visita.setRotacionBiodiversidad(source.getRotacionBiodiversidad());
//		visita.setComentariosRotacionBiodiversidad(source.getComentariosRotacionBiodiversidad());
//		visita.setAspiracionRotacionBiodiversidad(source.getAspiracionRotacionBiodiversidad());
//		visita.setSugerenciaRotacionBiodiversidad(source.getSugerenciaRotacionBiodiversidad());
//		
//		visita.setVerdurasVariadasCampo(source.getVerdurasVariadasCampo());
//		visita.setComentariosVerdurasVariadasCampo(source.getComentariosVerdurasVariadasCampo());
//		visita.setAspiracionVerdurasVariadasCampo(source.getAspiracionVerdurasVariadasCampo());
//		visita.setSugerenciaVerdurasVariadasCampo(source.getSugerenciaVerdurasVariadasCampo());
//		
//		visita.setVerdurasVariadasInvernaculo(source.getVerdurasVariadasInvernaculo());
//		visita.setComentariosVerdurasVariadasInvernaculo(source.getComentariosVerdurasVariadasInvernaculo());
//		visita.setAspiracionVerdurasVariadasInvernaculo(source.getAspiracionVerdurasVariadasCampo());
//		visita.setSugerenciaVerdurasVariadasInvernaculo(source.getSugerenciaVerdurasVariadasInvernaculo());
//		
//		visita.setCombinaciones(source.getCombinaciones());
//		visita.setComentariosCombinaciones(source.getComentariosCombinaciones());
//		visita.setAspiracionCombinaciones(source.getAspiracionCombinaciones());
//		visita.setSugerenciaCombinaciones(source.getSugerenciaCombinaciones());
//		
//		visita.setBarrerasCampo(source.getBarrerasCampo());
//		visita.setComentariosBarrerasCampo(source.getComentariosBarrerasCampo());
//		visita.setAspiracionBarrerasCampo(source.getAspiracionBarrerasCampo());
//		visita.setSugerenciaBarrerasCampo(source.getSugerenciaBarrerasCampo());
//		
//		visita.setBarrerasInvernaculo(source.getBarrerasInvernaculo());
//		visita.setComentariosBarrerasInvernaculo(source.getComentariosBarrerasInvernaculo());
//		visita.setAspiracionBarrerasInvernaculo(source.getAspiracionBarrerasInvernaculo());
//		visita.setSugerenciaBarrerasInvernaculo(source.getSugerenciaBarrerasInvernaculo());
//		
//		visita.setCorredorBiologicoCampo(source.getCorredorBiologicoCampo());
//		visita.setComentariosCorredorBiologicoCampo(source.getComentariosCorredorBiologicoCampo());
//		visita.setAspiracionCorredorBiologicoCampo(source.getAspiracionCorredorBiologicoCampo());
//		visita.setSugerenciaCorredorBiologicoCampo(source.getSugerenciaCorredorBiologicoCampo());
//		
//		visita.setCorredorBiologicoInvernaculo(source.getCorredorBiologicoInvernaculo());
//		visita.setComentariosCorredorBiologicoInvernaculo(source.getComentariosCorredorBiologicoInvernaculo());
//		visita.setAspiracionCorredorBiologicoInvernaculo(source.getAspiracionCorredorBiologicoInvernaculo());
//		visita.setSugerenciaCorredorBiologicoInvernaculo(source.getSugerenciaCorredorBiologicoInvernaculo());
		
		// Fortalecimiento nutrición, estructura y vida del suelo
		
//		visita.setCoberturaVegetal(source.getCoberturaVegetal());
//		visita.setComentariosCoberturaVegetal(source.getComentariosCoberturaVegetal());
//		visita.setAspiracionCoberturaVegetal(source.getAspiracionCoberturaVegetal());
//		visita.setSugerenciaCoberturaVegetal(source.getSugerenciaCoberturaVegetal());
//		
//		visita.setAbonoVerde(source.getAbonoVerde());
//		visita.setComentariosAbonoVerde(source.getComentariosAbonoVerde());
//		visita.setAspiracionAbonoVerde(source.getAspiracionAbonoVerde());
//		visita.setSugerenciaAbonoVerde(source.getSugerenciaAbonoVerde());
//		
//		visita.setIncorporacionAbonos(source.getIncorporacionAbonos());
//		visita.setComentariosIncorporacionAbonos(source.getComentariosIncorporacionAbonos());
//		visita.setAspiracionIncorporacionAbonos(source.getAspiracionIncorporacionAbonos());
//		visita.setSugerenciaIncorporacionAbonos(source.getSugerenciaIncorporacionAbonos());
//		
//		visita.setRotacionFortalecimiento(source.getRotacionFortalecimiento());
//		visita.setComentariosRotacionFortalecimiento(source.getComentariosRotacionFortalecimiento());
//		visita.setAspiracionRotacionFortalecimiento(source.getAspiracionRotacionFortalecimiento());
//		visita.setSugerenciaRotacionFortalecimiento(source.getSugerenciaRotacionFortalecimiento());
//		
//		visita.setObservacionDirecta(source.getObservacionDirecta());
//		visita.setComentariosObservacionDirecta(source.getComentariosObservacionDirecta());
//		visita.setAspiracionObservacionDirecta(source.getAspiracionObservacionDirecta());
//		visita.setSugerenciaObservacionDirecta(source.getSugerenciaObservacionDirecta());
	
		visita.setFechaCreacion(OffsetDateTime.now());
		visita.setFechaActualizacion(OffsetDateTime.now());
		
		visita.setUsuarioOperacion(source.getUsuarioOperacion());
		
		
		return visita;
	}


}
