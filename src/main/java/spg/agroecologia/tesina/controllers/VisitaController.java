package spg.agroecologia.tesina.controllers;

import java.io.IOException;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.dtos.requests.VisitaDTO;
import spg.agroecologia.tesina.dtos.responses.VisitaResponse;
import spg.agroecologia.tesina.entities.Visita;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.services.VisitaService;
import spg.agroecologia.tesina.validations.VisitaValidation;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/visitas")
public class VisitaController {

	private final VisitaService visitaService;
	private final VisitaValidation visitaValidation;
	
	@ResponseStatus(value = HttpStatus.OK)
	@GetMapping("/")
	public List<VisitaResponse> getVisitas() throws ResourceNotFoundExc {
		return this.visitaService.getVisitas();
	}
	
	@GetMapping("/{id}")
	@ResponseStatus(value = HttpStatus.OK)
	public VisitaResponse getVisitaById(@PathVariable Long id) throws ResourceNotFoundExc {
		return this.visitaService.getVisita(id);
	}

	@ApiOperation(value = "Retorna el listado de visitas según la quinta")
	@GetMapping("/quinta/{quintaId}")
	@ResponseStatus(value = HttpStatus.OK)
	public List<VisitaResponse> getAllVisitasByQuintaID(@PathVariable Long quintaId) throws ResourceNotFoundExc {
		return visitaService.getByQuintaID(quintaId);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Agrega una visita a la quinta que se envía como parámetro dentro de visitaDTO")
	@RequestMapping(path = "/", method = RequestMethod.POST, consumes = { MediaType.MULTIPART_FORM_DATA_VALUE})
	@ResponseStatus(value = HttpStatus.CREATED)
	public VisitaResponse saveVisita(@RequestPart("visitaDTO") VisitaDTO visitaDTO, @RequestPart(required = false, value = "files") List<MultipartFile> files) throws BadRequestExc, IOException, ResourceNotFoundExc {
		return visitaService.save(visitaDTO, files);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Elimina una visita según su ID")
	@DeleteMapping("/{id}")
	@ResponseStatus(value = HttpStatus.OK)
	public void deleteByID(@PathVariable Long id) throws BadRequestExc, ResourceNotFoundExc {
		this.visitaValidation.validateID(id);
		this.visitaService.deleteVisitaByID(id);
	}

	@ApiOperation(value = "Actualiza una visita según su ID. Puede editar cualquiera que esté agregado en la visita como integrante")
	@RequestMapping(path = "/{id}", method = RequestMethod.PUT, consumes = { MediaType.MULTIPART_FORM_DATA_VALUE})
	@ResponseStatus(value = HttpStatus.OK)
	public VisitaResponse updateVisita(@PathVariable Long id, @RequestPart("visitaDTO") VisitaDTO visitaDTO, @RequestPart(required = false, value = "files") List<MultipartFile> files) throws BadRequestExc, ResourceNotFoundExc {
		if (id == null) {
			log.error("El parámetro 'ID' es obligatorio.");
			throw new BadRequestExc("El parámetro 'ID' es obligatorio.");
		}
		Visita visita = this.visitaService.get(id);
		return this.visitaService.updateVisita(visita, visitaDTO, files);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Cierra la visita")
	@PutMapping("cerrarVisita/{id}")
	@ResponseStatus(value = HttpStatus.OK)
	public VisitaResponse cerrarVisita(@PathVariable Long id) throws BadRequestExc, ResourceNotFoundExc {
		return this.visitaService.cerrarVisita(id);
	}
	
}
