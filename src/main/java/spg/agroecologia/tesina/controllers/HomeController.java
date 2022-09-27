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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.dtos.requests.HomeDTO;
import spg.agroecologia.tesina.dtos.requests.QuintaDTO;
import spg.agroecologia.tesina.dtos.responses.ResponseDTO;
import spg.agroecologia.tesina.entities.Home;
import spg.agroecologia.tesina.entities.Quinta;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ConflictEmailExc;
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
	public ResponseEntity<ResponseDTO> getHome() {
		log.info("Request received for GET [/home/]");
		Home home= this.homeService.getHome();
		if (home == null) {
			return new ResponseEntity<ResponseDTO>(new ResponseDTO(true, "No hay home cargado.", HttpStatus.NO_CONTENT, new ArrayList<>()), HttpStatus.NO_CONTENT);	
		}
		return new ResponseEntity<ResponseDTO>(new ResponseDTO(true, "Home devuelto", HttpStatus.OK, new ArrayList<>(Arrays.asList(home))), HttpStatus.OK);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Guarda datos a mostrar en el home. Debe ser administrador")
	@PostMapping("/")
	public ResponseEntity<ResponseDTO> saveHome(@RequestBody HomeDTO homeDTO) throws BadRequestExc {
		log.info("Request received for POST [/home/]");
		if (homeDTO.getInfo().isEmpty()) {
			throw new BadRequestExc("El campo 'homeInfo' es requerido");
		}
		Home homeGuardada= this.homeService.saveHome(homeDTO);
		return new ResponseEntity<ResponseDTO>(new ResponseDTO(true, "Home guardado", HttpStatus.OK, new ArrayList<>(Arrays.asList(homeGuardada))), HttpStatus.OK);
	}

}
