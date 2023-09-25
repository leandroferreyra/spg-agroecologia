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
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import spg.agroecologia.tesina.dtos.requests.QuintaDTO;
import spg.agroecologia.tesina.dtos.responses.ImagenResponse;
import spg.agroecologia.tesina.dtos.responses.QuintaResponse;
import spg.agroecologia.tesina.entities.ImagenQuinta;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.services.ImagenQuintaService;

@RequiredArgsConstructor
@RestController
@RequestMapping("/imagenQuinta")
public class ImagenQuintaController {
	
	private final ImagenQuintaService imagenQuintaService;
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Guarda una imagen en la bbdd. Debe ser administrador")
	@RequestMapping(path = "/{quintaId}", method = RequestMethod.POST, consumes = { MediaType.MULTIPART_FORM_DATA_VALUE})
	@ResponseStatus(value = HttpStatus.OK)
	public List<ImagenResponse> guardarImagenQuinta(@PathVariable Integer quintaId,@RequestPart(required = false, value = "files") List<MultipartFile> files) throws BadRequestExc, IOException, ResourceNotFoundExc {
		return this.imagenQuintaService.saveImagen(quintaId, files);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Elimina una imagen de la quinta según su ID. Debe ser administrador")
	@DeleteMapping("/deleteByID/{id}")
	@ResponseStatus(value = HttpStatus.OK)
	public void deleteByID(@PathVariable Long id) throws BadRequestExc {
		this.imagenQuintaService.deleteImagenById(id);
	}

}
