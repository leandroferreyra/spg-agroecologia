package spg.agroecologia.tesina.controllers;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.util.ReflectionUtils;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.dtos.requests.QuintaDTO;
import spg.agroecologia.tesina.dtos.requests.UsuarioDTO;
import spg.agroecologia.tesina.dtos.responses.QuintaResponse;
import spg.agroecologia.tesina.entities.Quinta;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ConflictEmailExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.mappers.QuintaDTOToQuinta;
import spg.agroecologia.tesina.services.ImageService;
import spg.agroecologia.tesina.services.QuintaService;
import spg.agroecologia.tesina.validations.QuintaValidation;

@Slf4j
@RestController
@RequestMapping("/quintas")
@CrossOrigin
public class QuintaController {
	
	
	@Autowired
	private QuintaService quintaService;
	
	@Autowired
	private ImageService imageService;
	
	@Autowired
	private QuintaValidation quintaValidation;
	
	@ApiOperation(value = "Retorna todas las quintas")
	@GetMapping("/")
	public ResponseEntity<List<QuintaResponse>> getQuintas() {
		log.info("Request received for GET [/quintas/]");
		return new ResponseEntity<>(this.quintaService.getAllQuintas() , HttpStatus.OK);
	}
	
	@ApiOperation(value = "Retorna una quinta según su ID")
	@GetMapping("/{id}")
	public ResponseEntity<QuintaResponse> getQuintaById(@PathVariable Long id) throws BadRequestExc, ResourceNotFoundExc {
		log.info("Request received for GET [/quintas/:id]");
		return new ResponseEntity<>(this.quintaService.getQuinta(id), HttpStatus.OK);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Guarda una quinta en la bbdd. Debe ser administrador")
	@PostMapping("/")
	@ResponseStatus(value = HttpStatus.OK)
	public QuintaResponse saveQuinta(@RequestBody QuintaDTO quinta) throws BadRequestExc {
		log.info("Request received for POST [/quintas/]");
		this.quintaValidation.validateQuinta(quinta);
		return this.quintaService.saveQuinta(quinta);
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
		this.imageService.deleteImageByQuinta(id);
	}
	
//	@PreAuthorize("hasRole('ADMIN')")
//	@ApiOperation(value = "Actualiza una quinta según su ID. Debe ser administrador")
//	@PatchMapping("/updateQuinta/{id}")
//	@ResponseStatus(value = HttpStatus.OK)
//	public void updateQuintaByID(@PathVariable Long id, @RequestBody Map<Object, Object> fields) throws BadRequestExc, ResourceNotFoundExc {
//		log.info("Request received for UPDATE(PATCH) [/quintas/updateQuinta/:id]");
//		if (id == null) {
//			log.error("El parámetro 'ID' es obligatorio.");
//			throw new BadRequestExc("El parámetro 'ID' es obligatorio.");
//		}
//		QuintaResponse q = this.quintaService.getQuinta(id);
//		fields.forEach((key, value) -> {
//			Field field = ReflectionUtils.findField(Quinta.class, (String) key);
//			field.setAccessible(true);
//			ReflectionUtils.setField(field, q, value);
//		});
//		Quinta quinta = new Quinta();
//		quinta.setId(q.getId());
//		quinta.setComentarios(q.getComentarios());
//		quinta.setDireccion(q.getDireccion());
//		quinta.setFechaActualizacion();
//		this.quintaService.updateQuintaByID(quinta);
//	}

	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Actualiza una quinta según su ID. Debe ser administrador")
	@PutMapping("/{id}")
	@ResponseStatus(value = HttpStatus.OK)
	public void updateQuinta(@PathVariable Long id, @RequestBody QuintaDTO quintaDTO) throws BadRequestExc, ResourceNotFoundExc {
		if (id == null) {
			log.error("El parámetro 'ID' es obligatorio.");
			throw new BadRequestExc("El parámetro 'ID' es obligatorio.");
		}
		this.quintaValidation.validateQuinta(quintaDTO);
		QuintaResponse q = this.quintaService.getQuinta(id);
		this.quintaService.updateQuinta(q, quintaDTO);
	}


}
