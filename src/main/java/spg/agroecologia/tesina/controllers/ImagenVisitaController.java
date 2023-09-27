package spg.agroecologia.tesina.controllers;

import java.io.IOException;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import spg.agroecologia.tesina.dtos.responses.ImagenResponse;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.services.ImagenVisitaService;

@RequiredArgsConstructor
@RestController
@RequestMapping("/imagenVisita")
public class ImagenVisitaController {
	
	private final ImagenVisitaService imagenVisitaService;
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Guarda imagenes de visita en la bbdd. Debe ser administrador")
	@RequestMapping(path = "/{visitaId}", method = RequestMethod.POST, consumes = { MediaType.MULTIPART_FORM_DATA_VALUE})
	@ResponseStatus(value = HttpStatus.OK)
	public List<ImagenResponse> guardarImagenVisita(@PathVariable Integer visitaId,
					@RequestPart(required = false, value = "files") List<MultipartFile> files,
					@RequestParam String comentarioImagenes) throws BadRequestExc, IOException, ResourceNotFoundExc {
		return this.imagenVisitaService.saveImagen(visitaId, files, comentarioImagenes);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Elimina una imagen de la quinta según su ID. Debe ser administrador")
	@DeleteMapping("/deleteByID/{id}")
	@ResponseStatus(value = HttpStatus.OK)
	public void deleteByID(@PathVariable Long id) throws BadRequestExc {
		this.imagenVisitaService.deleteImagenById(id);
	}

}
