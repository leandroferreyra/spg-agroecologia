package spg.agroecologia.tesina.controllers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.dtos.requests.EstrategiaDTO;
import spg.agroecologia.tesina.dtos.requests.QuintaDTO;
import spg.agroecologia.tesina.dtos.responses.ResponseDTO;
import spg.agroecologia.tesina.entities.Estrategia;
import spg.agroecologia.tesina.entities.Quinta;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ConflictEmailExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.services.EstrategiaService;
import spg.agroecologia.tesina.validations.EstrategiaValidation;

@Slf4j
@RestController
@RequestMapping("/estrategias")
@CrossOrigin
public class EstrategiaController {
	
	@Autowired
	private EstrategiaService estrategiaService;
	
	@Autowired
	private EstrategiaValidation estrategiaValidation;
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Guarda una estrategia en la bbdd. Debe ser administrador")
	@PostMapping("/")
	@ResponseStatus(value = HttpStatus.CREATED)
	public void saveEstrategia(@RequestBody EstrategiaDTO estrategia) throws BadRequestExc {
		log.info("Request received for POST [/estrategias/]");
		this.estrategiaValidation.validateEstrategia(estrategia);
		this.estrategiaService.guardarEstrategia(estrategia);
	}
	
	@ApiOperation(value = "Retorna todas las estrategias")
	@GetMapping("/")
	public ResponseEntity<List<Estrategia>> getQuintas() {
		log.info("Request received for GET [/estrategias/]");
		List<Estrategia> estrategias= this.estrategiaService.getAllEstrategias();
		return new ResponseEntity<List<Estrategia>>(estrategias, HttpStatus.OK);
	}
	
	@ApiOperation(value = "Retorna estrategia por nombre")
	@GetMapping("/findByNombre/{nombre}")
	public ResponseEntity<Estrategia> getEstrategiaPorNombre(@PathVariable String nombre) throws ResourceNotFoundExc, BadRequestExc {
		log.info("Request received for GET [/estrategias/findByNombre/:nombre]");
 		return new ResponseEntity<Estrategia>(this.estrategiaService.getByNombre(nombre), HttpStatus.OK);
	}
	
	
	
	
}
