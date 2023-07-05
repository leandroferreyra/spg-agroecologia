package spg.agroecologia.tesina.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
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
import spg.agroecologia.tesina.dtos.requests.PosicionDTO;
import spg.agroecologia.tesina.dtos.requests.PrincipioAgroecologicoDTO;
import spg.agroecologia.tesina.dtos.responses.ParametroResponse;
import spg.agroecologia.tesina.dtos.responses.PosicionResponse;
import spg.agroecologia.tesina.dtos.responses.PrincipioAgroecologicoResponse;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.services.PosicionService;
import spg.agroecologia.tesina.services.PrincipioAgroecologicoService;

@Slf4j
@RestController
@RequestMapping("/principios")
@CrossOrigin
public class PrincipioAgroecologicoController {
	
	@Autowired
	private PrincipioAgroecologicoService service;
	
	@GetMapping("/")
	public ResponseEntity<List<PrincipioAgroecologicoResponse>> getPrincipios() throws ResourceNotFoundExc {
		return new ResponseEntity<List<PrincipioAgroecologicoResponse>>(this.service.getPrincipiosAgroecologicos(), HttpStatus.OK);
	}
	
	@GetMapping("/habilitados")
	public ResponseEntity<List<PrincipioAgroecologicoResponse>> getParametrosHabilitados() throws ResourceNotFoundExc {
		return new ResponseEntity<List<PrincipioAgroecologicoResponse>>(this.service.getPrincipiosAgroecologicosHabilitados(), HttpStatus.OK);
	}
	
//	@GetMapping("/{id}")
//	public ResponseEntity<PosicionResponse> getParametro(@PathVariable Integer id) throws ResourceNotFoundExc {
//		return new ResponseEntity<PosicionResponse>(this.posicionService.getPosicion(id), HttpStatus.OK);
//	}
		
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping("/")
	@ResponseStatus(value = HttpStatus.CREATED)
	public PrincipioAgroecologicoResponse save(@RequestBody PrincipioAgroecologicoDTO principioAgroecologicoDTO) throws ResourceNotFoundExc, BadRequestExc {
		return this.service.save(principioAgroecologicoDTO);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Habilita / Deshabilita un principio según su ID")
	@PutMapping("/updateStatus/{id}")
	@ResponseStatus(value = HttpStatus.OK)
	public void updateStatus(@PathVariable Long id) throws BadRequestExc, ResourceNotFoundExc {
		this.service.updateStatus(id);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Modifica el nombre de una posición según su ID")
	@PutMapping("/updateNombre/{id}")
	@ResponseStatus(value = HttpStatus.OK)
	public void updateStatus(@PathVariable Long id, @RequestBody PrincipioAgroecologicoDTO principioAgroecologicoDTO) throws BadRequestExc, ResourceNotFoundExc {
		this.service.updateNombre(id, principioAgroecologicoDTO);
	}
	
}
