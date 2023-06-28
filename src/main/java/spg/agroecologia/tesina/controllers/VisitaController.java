package spg.agroecologia.tesina.controllers;

import java.lang.reflect.Field;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.util.ReflectionUtils;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.dtos.requests.ParametroEnum;
import spg.agroecologia.tesina.dtos.requests.VisitaDTO;
import spg.agroecologia.tesina.dtos.requests.VisitaParametroDTO;
import spg.agroecologia.tesina.dtos.responses.ResponseDTO;
import spg.agroecologia.tesina.entities.Parametro;
import spg.agroecologia.tesina.entities.Quinta;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.entities.Visita;
import spg.agroecologia.tesina.entities.VisitaParametro;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.mappers.VisitaDTOToVisita;
import spg.agroecologia.tesina.services.ParametroService;
import spg.agroecologia.tesina.services.QuintaService;
import spg.agroecologia.tesina.services.VisitaService;
import spg.agroecologia.tesina.validations.VisitaValidation;

@Slf4j
@RestController
@RequestMapping("/visitas")
@CrossOrigin
public class VisitaController {

	@Autowired
	private VisitaService visitaService;

	@Autowired
	private QuintaService quintaService;

	@Autowired
	private VisitaDTOToVisita mapperVisita;

	@Autowired
	private VisitaValidation visitaValidation;
	
	@Autowired
	private ParametroService parametroService;

	@GetMapping("/{id}")
	public ResponseEntity<ResponseDTO> getVisitaById(@PathVariable Long id) {
		log.info("Request received for GET [/visitas/:id]");
		Optional<Visita> visita = this.visitaService.getVisita(id);
		if (visita.isPresent()) {
			Visita v = visita.get();
			return new ResponseEntity<ResponseDTO>(
					new ResponseDTO(true, "Visita encontrada", HttpStatus.OK, new ArrayList<>(Arrays.asList(v))),
					HttpStatus.OK);
		}
		return new ResponseEntity<ResponseDTO>(
				new ResponseDTO(true, "No se encontró visita con ID: " + id, HttpStatus.NOT_FOUND, new ArrayList<>()),
				HttpStatus.NOT_FOUND);
	}

	@ApiOperation(value = "Retorna el listado de visitas según la quinta")
	@GetMapping("/quinta/{quintaId}")
	public ResponseEntity<ResponseDTO> getAllVisitasByQuintaID(@PathVariable Long quintaId) throws ResourceNotFoundExc {
		log.info("Request received for GET [/visitas/quinta/:quintaId]");
		if (!quintaService.existsQuintaByID(quintaId)) {
			throw new ResourceNotFoundExc("No existe quinta con ID: " + quintaId);
		}
		List<Visita> visitas = visitaService.getByQuintaID(quintaId);
		return new ResponseEntity<ResponseDTO>(new ResponseDTO(true, "Visitas encontradas: " + visitas.size(),
				HttpStatus.OK, new ArrayList<>(visitas)), HttpStatus.OK);
	}

//	@PreAuthorize("hasRole('ADMIN')")
//	@ApiOperation(value = "Agrega una visita a la quinta que se envía como parámetro dentro de visitaDTO")
//	@PostMapping("/quinta")
//	public ResponseEntity<ResponseDTO> crearVisita(@RequestBody VisitaDTO visitaDTO) throws ResourceNotFoundExc {
//		log.info("Request received for POST [/visitas/quinta]");
//		Optional<Quinta> q = this.quintaService.getQuinta(visitaDTO.getQuintaId());
//		if (!q.isPresent()) {
//			throw new ResourceNotFoundExc("No existe quinta con ID: " + (visitaDTO.getQuintaId()));
//		}
//		Quinta quinta = q.get();
//		Visita visita = this.mapperVisita.convert(visitaDTO);
//		visita.setQuinta(quinta);
//		Visita visitaGuardada = this.visitaService.saveVisita(visita);
//		return new ResponseEntity<ResponseDTO>(
//				new ResponseDTO(true, "Visita guardada", HttpStatus.OK, new ArrayList<>(Arrays.asList(visitaGuardada))),
//				HttpStatus.CREATED);
//	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Agrega una visita a la quinta que se envía como parámetro dentro de visitaDTO")
	@PostMapping("/quinta")
	@ResponseStatus(value = HttpStatus.CREATED)
	public void crearVisita(@RequestBody VisitaDTO visitaDTO) throws ResourceNotFoundExc {
		log.info("Request received for POST [/visitas/quinta]");
		Optional<Quinta> q = this.quintaService.getQuinta(visitaDTO.getQuintaId());
		if (!q.isPresent()) {
			throw new ResourceNotFoundExc("No existe quinta con ID: " + (visitaDTO.getQuintaId()));
		}
		Quinta quinta = q.get();
		visitaService.save(visitaDTO, quinta);
//		return new ResponseEntity<ResponseDTO>(
//				new ResponseDTO(true, "Visita guardada", HttpStatus.OK, new ArrayList<>(Arrays.asList(visitaGuardada))),
//				HttpStatus.CREATED);
	}
	
	

	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Elimina una visita según su ID")
	@DeleteMapping("/deleteByID/{id}")
	public ResponseEntity<ResponseDTO> deleteByID(@PathVariable Long id) throws BadRequestExc {
		log.info("Request received for DELETE [/visitas/deleteByID/:id]");
		this.visitaValidation.validateID(id);
		Optional<Visita> v = this.visitaService.getVisita(id);
		if (v.isPresent()) {
			this.visitaService.deleteVisitaByID(id);
			return new ResponseEntity<ResponseDTO>(
					new ResponseDTO(true, "Visita eliminada", HttpStatus.OK, new ArrayList<>(Arrays.asList(v.get()))),
					HttpStatus.OK);
		}
		return new ResponseEntity<ResponseDTO>(
				new ResponseDTO(true, "Visita no existe con id " + id, HttpStatus.NOT_FOUND, new ArrayList<>()),
				HttpStatus.NOT_FOUND);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Actualiza una visita según su ID. Debe ser administrador")
	@PatchMapping("/updateVisita/{id}")
	public ResponseEntity<ResponseDTO> updateQuintaByID(@PathVariable Long id, @RequestBody Map<Object, Object> fields) throws BadRequestExc {
		log.info("Request received for UPDATE(PATCH) [/visitas/updateVisita/:id]");
		if (id == null) {
			log.error("El parámetro 'ID' es obligatorio.");
			throw new BadRequestExc("El parámetro 'ID' es obligatorio.");
		}
		Optional<Visita> v = this.visitaService.getVisita(id);
		if (v.isPresent()) {
			fields.forEach((key, value) -> {
				Field field = ReflectionUtils.findField(Visita.class, (String) key);
				field.setAccessible(true);
				ReflectionUtils.setField(field, v.get(), value);
			});
			Visita visitaActualizada = this.visitaService.updateVisita(v.get());
			return new ResponseEntity<ResponseDTO>(new ResponseDTO(true, "Visita actualizada correctamente", HttpStatus.OK, new ArrayList<>(Arrays.asList(visitaActualizada))),HttpStatus.OK);
		}
		return new ResponseEntity<ResponseDTO>(new ResponseDTO(false, "Visita no existe con id "+id, HttpStatus.NOT_FOUND, new ArrayList<>()),HttpStatus.NOT_FOUND);
	}
}
