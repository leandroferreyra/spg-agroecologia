package spg.agroecologia.tesina.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.dtos.requests.VisitaDTO;
import spg.agroecologia.tesina.dtos.responses.VisitaResponse;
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
	private VisitaValidation visitaValidation;
	
	@GetMapping("/{id}")
	public ResponseEntity<VisitaResponse> getVisitaById(@PathVariable Long id) throws ResourceNotFoundExc {
		return new ResponseEntity<>(this.visitaService.getVisita(id), HttpStatus.OK);
	}

	@ApiOperation(value = "Retorna el listado de visitas según la quinta")
	@GetMapping("/quinta/{quintaId}")
	public ResponseEntity<List<VisitaResponse>> getAllVisitasByQuintaID(@PathVariable Long quintaId) throws ResourceNotFoundExc {
		List<VisitaResponse> visitas = visitaService.getByQuintaID(quintaId);
		return new ResponseEntity<>(visitas, HttpStatus.OK);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Agrega una visita a la quinta que se envía como parámetro dentro de visitaDTO")
	@PostMapping("/")
	@ResponseStatus(value = HttpStatus.CREATED)
	public VisitaResponse crearVisita(@RequestBody VisitaDTO visitaDTO) throws ResourceNotFoundExc {
		return visitaService.save(visitaDTO);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Elimina una visita según su ID")
	@DeleteMapping("/{id}")
	@ResponseStatus(value = HttpStatus.OK)
	public void deleteByID(@PathVariable Long id) throws BadRequestExc, ResourceNotFoundExc {
		this.visitaValidation.validateID(id);
		this.visitaService.deleteVisitaByID(id);
	}

//	@PreAuthorize("hasRole('ADMIN')")
//	@ApiOperation(value = "Actualiza una visita según su ID. Debe ser administrador")
//	@PatchMapping("/updateVisita/{id}")
//	@ResponseStatus(value = HttpStatus.OK)
//	public void updateQuintaByID(@PathVariable Long id, @RequestBody Map<Object, Object> fields) throws BadRequestExc, ResourceNotFoundExc {
//		log.info("Request received for UPDATE(PATCH) [/visitas/updateVisita/:id]");
//		if (id == null) {
//			log.error("El parámetro 'ID' es obligatorio.");
//			throw new BadRequestExc("El parámetro 'ID' es obligatorio.");
//		}
//		Visita v = this.visitaService.getVisita(id);
//			fields.forEach((key, value) -> {
//				Field field = ReflectionUtils.findField(Visita.class, (String) key);
//				field.setAccessible(true);
//				ReflectionUtils.setField(field, v, value);
//			});
//		this.visitaService.updateVisita(v);
//	}
}
