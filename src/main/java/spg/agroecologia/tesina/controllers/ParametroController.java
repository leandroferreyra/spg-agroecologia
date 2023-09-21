package spg.agroecologia.tesina.controllers;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import spg.agroecologia.tesina.dtos.requests.ParametroDTO;
import spg.agroecologia.tesina.dtos.responses.ParametroResponse;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.services.ParametroService;

@RequiredArgsConstructor
@RestController
@RequestMapping("/parametros")
public class ParametroController {

	private final ParametroService parametroService;

	@GetMapping("/")
	@ResponseStatus(value = HttpStatus.OK)
	public List<ParametroResponse> getParametros() throws ResourceNotFoundExc {
		return this.parametroService.getAllParametros();
	}
	
	@GetMapping("/habilitados")
	@ResponseStatus(value = HttpStatus.OK)
	public List<ParametroResponse> getParametrosHabilitados() throws ResourceNotFoundExc {
		return this.parametroService.getParametrosHabilitados();
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Agrega un nuevo parámetro para las visitas")
	@PostMapping("/")
	@ResponseStatus(value = HttpStatus.CREATED)
	public ParametroResponse crearParametro(@RequestBody ParametroDTO parametroDTO) throws ResourceNotFoundExc, BadRequestExc {
		return this.parametroService.guardarParametro(parametroDTO);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Modifica datos de un parámetro según su ID")
	@PutMapping("/{id}")
	@ResponseStatus(value = HttpStatus.OK)
	public void updateStatus(@PathVariable Long id, @RequestBody ParametroDTO parametroDTO) throws BadRequestExc, ResourceNotFoundExc {
		this.parametroService.update(id, parametroDTO);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Habilita / Deshabilita un parámetro según su ID")
	@PutMapping("/updateStatus/{id}")
	@ResponseStatus(value = HttpStatus.OK)
	public void updateStatus(@PathVariable Long id) throws BadRequestExc, ResourceNotFoundExc {
		this.parametroService.updateStatus(id);
	}

}
