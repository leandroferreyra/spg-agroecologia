package spg.agroecologia.tesina.validations;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.dtos.requests.QuintaDTO;
import spg.agroecologia.tesina.dtos.requests.UsuarioDTO;
import spg.agroecologia.tesina.exceptions.BadRequestExc;

@Slf4j
@Component
public class QuintaValidation {
	
	
	public void validateQuinta(QuintaDTO quinta) throws BadRequestExc {
		if (StringUtils.isBlank(quinta.getNombreQuinta())) {
			log.error("El parámetro 'NombreQuinta' es obligatorio.");
			throw new BadRequestExc("El parámetro 'NombreQuinta' es obligatorio.");
		}
		if (StringUtils.isBlank(quinta.getNombreProductor())) {
			log.error("El parámetro 'NombreProductor' es obligatorio.");
			throw new BadRequestExc("El parámetro 'NombreProductor' es obligatorio.");
		}
		if (StringUtils.isBlank(quinta.getDireccion())) {
			log.error("El parámetro 'Direccion' es obligatorio.");
			throw new BadRequestExc("El parámetro 'Direccion' es obligatorio.");
		}
		if (quinta.getSuperficieAgroecologiaCampo() == null) {
			log.error("El parámetro 'SuperficieAgroecologiaCampo' es obligatorio.");
			throw new BadRequestExc("El parámetro 'SuperficieAgroecologiaCampo' es obligatorio.");
		}
		if (quinta.getSuperficieAgroecologiaInvernaculo() == null) {
			log.error("El parámetro 'SuperficieAgroecologiaInvernaculo' es obligatorio.");
			throw new BadRequestExc("El parámetro 'SuperficieAgroecologiaInvernaculo' es obligatorio.");
		}
		if (quinta.getSuperficieTotalCampo() == null) {
			log.error("El parámetro 'SuperficieTotalCampo' es obligatorio.");
			throw new BadRequestExc("El parámetro 'SuperficieTotalCampo' es obligatorio.");
		}
		if (quinta.getSuperficieTotalInvernaculo() == null) {
			log.error("El parámetro 'SuperficieTotalInvernaculo' es obligatorio.");
			throw new BadRequestExc("El parámetro 'SuperficieTotalInvernaculo' es obligatorio.");
		}
		if (quinta.getSuperficieAgroecologiaCampo() > quinta.getSuperficieTotalCampo() || 
			quinta.getSuperficieAgroecologiaCampo() > quinta.getSuperficieTotalInvernaculo()) {
			log.error("El parámetro 'SuperficieAgroecologiaCampo' no puede ser mayor al total de campo o invernáculo.");
			throw new BadRequestExc("El parámetro 'SuperficieAgroecologiaCampo' no puede ser mayor al total de campo o invernáculo.");
		}
		if (quinta.getSuperficieAgroecologiaInvernaculo() > quinta.getSuperficieTotalCampo() || 
				quinta.getSuperficieAgroecologiaInvernaculo() > quinta.getSuperficieTotalInvernaculo()) {
				log.error("El parámetro 'SuperficieAgroecologiaInvernaculo' no puede ser mayor al total de campo o invernáculo.");
				throw new BadRequestExc("El parámetro 'SuperficieAgroecologiaInvernaculo' no puede ser mayor al total de campo o invernáculo.");
		}
	}
	
	public void validateID(Long id) throws BadRequestExc {
		if (id == null) {
			log.error("El parámetro 'ID' es obligatorio.");
			throw new BadRequestExc("El parámetro 'ID' es obligatorio.");
		}
	}


}
