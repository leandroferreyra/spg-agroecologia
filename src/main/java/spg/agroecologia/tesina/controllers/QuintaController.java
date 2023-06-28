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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.dtos.requests.QuintaDTO;
import spg.agroecologia.tesina.dtos.requests.UsuarioDTO;
import spg.agroecologia.tesina.dtos.responses.ResponseDTO;
import spg.agroecologia.tesina.entities.Quinta;
import spg.agroecologia.tesina.entities.Usuario;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ConflictEmailExc;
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
	public ResponseEntity<ResponseDTO> getQuintas() {
		log.info("Request received for GET [/quintas/]");
		List<Quinta> quintas= this.quintaService.getAllQuintas();
		if (quintas.isEmpty()) {
			return new ResponseEntity<ResponseDTO>(new ResponseDTO(true, "Quintas devueltas", HttpStatus.OK, quintas), HttpStatus.NO_CONTENT);	
		}
		return new ResponseEntity<ResponseDTO>(new ResponseDTO(true, "Quintas devueltas", HttpStatus.OK, quintas), HttpStatus.OK);
	}
	
	@ApiOperation(value = "Retorna una quinta según su ID")
	@GetMapping("/{id}")
	public ResponseEntity<ResponseDTO> getQuintaById(@PathVariable Long id) throws BadRequestExc {
		log.info("Request received for GET [/quintas/:id]");
		Optional<Quinta> q= this.quintaService.getQuinta(id);
		if (q.isPresent()) {
			return new ResponseEntity<ResponseDTO>(new ResponseDTO(true,"Quinta encontrada", HttpStatus.OK, new ArrayList<>(Arrays.asList(q.get()))), HttpStatus.OK);
		}
		return new ResponseEntity<ResponseDTO>(new ResponseDTO(false,"No se encontró quinta con ID: "+id, HttpStatus.NOT_FOUND, new ArrayList<>()), HttpStatus.NOT_FOUND);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Guarda una quinta en la bbdd. Debe ser administrador")
	@PostMapping("/")
	public ResponseEntity<ResponseDTO> saveQuinta(@RequestBody QuintaDTO quinta) throws BadRequestExc, ConflictEmailExc {
		log.info("Request received for POST [/quintas/]");
		this.quintaValidation.validateQuinta(quinta);
		Quinta quintaGuardada= this.quintaService.saveQuinta(quinta);
		return new ResponseEntity<ResponseDTO>(new ResponseDTO(true, "Quinta guardada", HttpStatus.OK, new ArrayList<>(Arrays.asList(quintaGuardada))), HttpStatus.OK);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Elimina una quinta según su ID. Debe ser administrador")
	@DeleteMapping("/deleteByID/{id}")
	public ResponseEntity<ResponseDTO> deleteByID(@PathVariable Long id) throws BadRequestExc {
		log.info("Request received for DELETE [/quintas/deleteByID/:id]");
		if (id == null) {
			log.error("El parámetro 'ID' es obligatorio.");
			throw new BadRequestExc("El parámetro 'ID' es obligatorio.");
		}
		Optional<Quinta> q = this.quintaService.getQuinta(id);
		if (q.isPresent()) {
			this.quintaService.deleteQuintaByID(id);
			this.imageService.deleteImageByQuinta(id);
			return new ResponseEntity<ResponseDTO>(new ResponseDTO(true, "Quinta eliminada", HttpStatus.OK, new ArrayList<>(Arrays.asList(q.get()))),HttpStatus.OK);
		}
		return new ResponseEntity<ResponseDTO>(new ResponseDTO(false, "Quinta no existe con id "+id, HttpStatus.NOT_FOUND, new ArrayList<>()),HttpStatus.NOT_FOUND);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@ApiOperation(value = "Actualiza una quinta según su ID. Debe ser administrador")
	@PatchMapping("/updateQuinta/{id}")
	public ResponseEntity<ResponseDTO> updateQuintaByID(@PathVariable Long id, @RequestBody Map<Object, Object> fields) throws BadRequestExc {
		log.info("Request received for UPDATE(PATCH) [/quintas/updateQuinta/:id]");
		if (id == null) {
			log.error("El parámetro 'ID' es obligatorio.");
			throw new BadRequestExc("El parámetro 'ID' es obligatorio.");
		}
		Optional<Quinta> q = this.quintaService.getQuinta(id);
		if (q.isPresent()) {
			fields.forEach((key, value) -> {
				Field field = ReflectionUtils.findField(Quinta.class, (String) key);
				field.setAccessible(true);
				ReflectionUtils.setField(field, q.get(), value);
			});
			Quinta quintaActualizada = this.quintaService.updateQuintaByID(q.get());
			return new ResponseEntity<ResponseDTO>(new ResponseDTO(true, "Quinta actualizada correctamente", HttpStatus.OK, new ArrayList<>(Arrays.asList(quintaActualizada))),HttpStatus.OK);
		}
		return new ResponseEntity<ResponseDTO>(new ResponseDTO(false, "Quinta no existe con id "+id, HttpStatus.NOT_FOUND, new ArrayList<>()),HttpStatus.NOT_FOUND);
	}


}
