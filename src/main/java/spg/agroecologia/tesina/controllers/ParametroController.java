package spg.agroecologia.tesina.controllers;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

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
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.dtos.requests.ParametroDTO;
import spg.agroecologia.tesina.dtos.requests.ParametroEnum;
import spg.agroecologia.tesina.dtos.requests.VisitaDTO;
import spg.agroecologia.tesina.dtos.requests.VisitaParametroDTO;
import spg.agroecologia.tesina.dtos.responses.ParametroResponse;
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
@RequestMapping("/parametros")
@CrossOrigin
public class ParametroController {

	@Autowired
	private ParametroService parametroService;

//	@Autowired
//	private VisitaValidation visitaValidation;
	
	@GetMapping("/")
	public ResponseEntity<List<ParametroResponse>> getParametros() throws ResourceNotFoundExc {
		return new ResponseEntity<List<ParametroResponse>>(this.parametroService.getAllParametros(), HttpStatus.OK);
	}
	
	

//	@ApiOperation(value = "Retorna el listado de visitas según la quinta")
//	@GetMapping("/quinta/{quintaId}")
//	public ResponseEntity<List<Visita>> getAllVisitasByQuintaID(@PathVariable Long quintaId) throws ResourceNotFoundExc {
//		log.info("Request received for GET [/visitas/quinta/:quintaId]");
//		List<Visita> visitas = visitaService.getByQuintaID(quintaId);
//		return new ResponseEntity<List<Visita>>(visitas, HttpStatus.OK);
//	}

	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Agrega un nuevo parámetro para las visitas")
	@PostMapping("/")
	@ResponseStatus(value = HttpStatus.CREATED)
	public ParametroResponse crearParametro(@RequestBody ParametroDTO parametroDTO) throws ResourceNotFoundExc, BadRequestExc {
		return this.parametroService.guardarParametro(parametroDTO);
	}
	
//	@PreAuthorize("hasRole('ADMIN')")
//	@ApiOperation(value = "Agrega una visita a la quinta que se envía como parámetro dentro de visitaDTO")
//	@PostMapping("/quinta")
//	@ResponseStatus(value = HttpStatus.CREATED)
//	public void crearVisita(@RequestBody VisitaDTO visitaDTO) throws ResourceNotFoundExc {
//		log.info("Request received for POST [/visitas/quinta]");
//		visitaService.save(visitaDTO);
//	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Modifica el nombre de un parámetro según su ID")
	@PutMapping("/updateNombre/{id}")
	@ResponseStatus(value = HttpStatus.OK)
	public void updateStatus(@PathVariable Long id, @RequestBody ParametroDTO parametroDTO) throws BadRequestExc, ResourceNotFoundExc {
		this.parametroService.updateNombre(id, parametroDTO);
	}


	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Habilita / Deshabilita un parámetro según su ID")
	@PutMapping("/updateStatus/{id}")
	@ResponseStatus(value = HttpStatus.OK)
	public void updateStatus(@PathVariable Long id) throws BadRequestExc, ResourceNotFoundExc {
		this.parametroService.updateStatus(id);
	}
//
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
