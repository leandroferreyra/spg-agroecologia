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
	public ResponseEntity<ResponseDTO> saveEstrategia(@RequestBody EstrategiaDTO estrategia) throws BadRequestExc {
		log.info("Request received for POST [/estrategias/]");
		this.estrategiaValidation.validateEstrategia(estrategia);
		Estrategia estrategiaGuardada= this.estrategiaService.guardarEstrategia(estrategia);
		return new ResponseEntity<ResponseDTO>(new ResponseDTO(true, "Estrategia guardada", HttpStatus.OK, new ArrayList<>(Arrays.asList(estrategiaGuardada))), HttpStatus.OK);
	}
	
	@ApiOperation(value = "Retorna todas las estrategias")
	@GetMapping("/")
	public ResponseEntity<ResponseDTO> getQuintas() {
		log.info("Request received for GET [/estrategias/]");
		List<Estrategia> estrategias= this.estrategiaService.getAllEstrategias();
		if (estrategias.isEmpty()) {
			return new ResponseEntity<ResponseDTO>(new ResponseDTO(true, "Estrategias devueltas", HttpStatus.OK, estrategias), HttpStatus.NO_CONTENT);	
		}
		return new ResponseEntity<ResponseDTO>(new ResponseDTO(true, "Estrategias devueltas", HttpStatus.OK, estrategias), HttpStatus.OK);
	}
	
	@ApiOperation(value = "Retorna estrategia por nombre")
	@GetMapping("/findByNombre/{nombre}")
	public ResponseEntity<ResponseDTO> getEstrategiaPorNombre(@PathVariable String nombre) {
		log.info("Request received for GET [/estrategias/findByNombre/:nombre]");
 		Estrategia estrategia= this.estrategiaService.getByNombre(nombre);
		if (estrategia == null) {
			return new ResponseEntity<ResponseDTO>(new ResponseDTO(false,"No se encontró estrategia con nombre: "+nombre, HttpStatus.OK, new ArrayList<>()), HttpStatus.OK);
		}
		return new ResponseEntity<ResponseDTO>(new ResponseDTO(true, "Estrategia devuelta", HttpStatus.OK, new ArrayList<>(Arrays.asList(estrategia))), HttpStatus.OK);
	}
	
	
	
	
}
