package spg.agroecologia.tesina.controllers;

import java.io.IOException;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.dtos.requests.QuintaDTO;
import spg.agroecologia.tesina.dtos.responses.QuintaResponse;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.services.QuintaService;
import spg.agroecologia.tesina.validations.QuintaValidation;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/quintas")
public class QuintaController {
	
	
	private final QuintaService quintaService;
	private final QuintaValidation quintaValidation;
	
	@ApiOperation(value = "Retorna todas las quintas")
	@GetMapping("/")
	@ResponseStatus(value = HttpStatus.OK)
	public List<QuintaResponse> getQuintas() {
		return this.quintaService.getAllQuintas();
	}
	
	@ApiOperation(value = "Retorna una quinta según su ID")
	@GetMapping("/{id}")
	@ResponseStatus(value = HttpStatus.OK)
	public QuintaResponse getQuintaById(@PathVariable Long id) throws BadRequestExc, ResourceNotFoundExc {
		return this.quintaService.getQuinta(id);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Guarda una quinta en la bbdd. Debe ser administrador")
	@RequestMapping(path = "/", method = RequestMethod.POST, consumes = { MediaType.MULTIPART_FORM_DATA_VALUE})
	@ResponseStatus(value = HttpStatus.OK)
	public QuintaResponse saveQuinta(@RequestPart("quinta") QuintaDTO quinta, @RequestPart(required = false, value = "files") List<MultipartFile> files) throws BadRequestExc, IOException {
		this.quintaValidation.validateQuinta(quinta);
		return this.quintaService.saveQuinta(quinta, files);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Elimina una quinta según su ID. Debe ser administrador")
	@DeleteMapping("/deleteByID/{id}")
	@ResponseStatus(value = HttpStatus.OK)
	public void deleteByID(@PathVariable Long id) throws BadRequestExc, ResourceNotFoundExc {
		log.info("Request received for DELETE [/quintas/deleteByID/:id]");
		if (id == null) {
			log.error("El parámetro 'ID' es obligatorio.");
			throw new BadRequestExc("El parámetro 'ID' es obligatorio.");
		}
		this.quintaService.deleteQuintaByID(id);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Actualiza una quinta según su ID. Debe ser administrador")
	@RequestMapping(path = "/{id}", method = RequestMethod.PUT, consumes = { MediaType.MULTIPART_FORM_DATA_VALUE})
	@ResponseStatus(value = HttpStatus.OK)
	public QuintaResponse updateQuinta(@PathVariable Long id, @RequestPart("quinta") QuintaDTO quintaDTO, @RequestPart(required = false, value = "files") List<MultipartFile> files) throws BadRequestExc, ResourceNotFoundExc {
		if (id == null) {
			log.error("El parámetro 'ID' es obligatorio.");
			throw new BadRequestExc("El parámetro 'ID' es obligatorio.");
		}
		this.quintaValidation.validateQuinta(quintaDTO);
		QuintaResponse q = this.quintaService.getQuinta(id);
		return this.quintaService.updateQuinta(q, quintaDTO, files);
	}


}
