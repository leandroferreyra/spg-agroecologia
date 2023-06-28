package spg.agroecologia.tesina.controllers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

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
import org.springframework.web.bind.annotation.RestController;

import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.dtos.requests.HomeDTO;
import spg.agroecologia.tesina.dtos.requests.QuintaDTO;
import spg.agroecologia.tesina.dtos.responses.HomeResponse;
import spg.agroecologia.tesina.dtos.responses.ResponseDTO;
import spg.agroecologia.tesina.entities.Home;
import spg.agroecologia.tesina.entities.Quinta;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ConflictEmailExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.services.HomeService;

@Slf4j
@RestController
@RequestMapping("/home")
@CrossOrigin
public class HomeController {
	
	@Autowired
	private HomeService homeService;
	
	@ApiOperation(value = "Retorna el home a mostrar en el inicio")
	@GetMapping("/")
	public ResponseEntity<List<HomeResponse>> getHome() {
		log.info("Request received for GET [/home/]");
		List<HomeResponse> list =  this.homeService.getHome();
		return new ResponseEntity<List<HomeResponse>>(list, HttpStatus.OK);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Guarda datos a mostrar en el home. Debe ser administrador")
	@PostMapping("/")
	public ResponseEntity<HomeResponse> saveHome(@RequestBody HomeDTO homeDTO) throws BadRequestExc {
		log.info("Request received for POST [/home/]");
		HomeResponse response = this.homeService.saveHome(homeDTO);
		return new ResponseEntity<HomeResponse>(response , HttpStatus.OK);
	}
	
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Elimina un contenido según su ID. Debe ser administrador")
	@DeleteMapping("/deleteByID/{id}")
	public ResponseEntity<HomeResponse> deleteByID(@PathVariable Long id) throws BadRequestExc, ResourceNotFoundExc {
		log.info("Request received for DELETE [/home/deleteByID/:id]");
		HomeResponse home = this.homeService.getHomeByID(id);
		this.homeService.deleteByID(id);
		return new ResponseEntity<HomeResponse>(home, HttpStatus.OK);
	}

}
