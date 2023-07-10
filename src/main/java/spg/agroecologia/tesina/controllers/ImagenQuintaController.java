package spg.agroecologia.tesina.controllers;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import spg.agroecologia.tesina.services.ImagenQuintaService;

@RestController
@RequestMapping("/imagen_quinta")
@CrossOrigin
public class ImagenQuintaController {
	
	@Autowired
	private ImagenQuintaService imageService;
	
	@RequestMapping(path = "/{idQuinta}", method = RequestMethod.POST, consumes = { MediaType.MULTIPART_FORM_DATA_VALUE })
	public ResponseEntity<String> uplaodImage(@RequestParam("file") MultipartFile file, @PathVariable Long idQuinta) throws IOException {
 		System.out.println("Original Image Byte Size - " + file.getBytes().length);
//		imageService.guardarImagen(img);
		return new ResponseEntity<String>(HttpStatus.OK);
	}

}
