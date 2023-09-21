package spg.agroecologia.tesina.controllers;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import spg.agroecologia.tesina.dtos.requests.HomeDTO;
import spg.agroecologia.tesina.dtos.responses.HomeResponse;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.services.HomeService;

@RequiredArgsConstructor
@RestController
@RequestMapping("/home")
public class HomeController {
	
	private final HomeService homeService;
	
	@ApiOperation(value = "Retorna el home a mostrar en el inicio")
	@GetMapping("/")
	@ResponseStatus(value = HttpStatus.OK)
	public List<HomeResponse> getHome() {
		return this.homeService.getHome();
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Guarda datos a mostrar en el home. Debe ser administrador")
	@PostMapping("/")
	@ResponseStatus(value = HttpStatus.OK)
	public HomeResponse saveHome(@RequestBody HomeDTO homeDTO) throws BadRequestExc {
		return this.homeService.saveHome(homeDTO);
	}
	
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Elimina un contenido según su ID. Debe ser administrador")
	@DeleteMapping("/deleteByID/{id}")
	@ResponseStatus(value = HttpStatus.OK)
	public void deleteByID(@PathVariable Long id) throws BadRequestExc, ResourceNotFoundExc {
		this.homeService.deleteByID(id);
	}

}
