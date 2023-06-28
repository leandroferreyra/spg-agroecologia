package spg.agroecologia.tesina.controllers;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Optional;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.entities.ImageModel;
import spg.agroecologia.tesina.repositories.ImageRepository;
import spg.agroecologia.tesina.services.ImageService;

@Slf4j
@RestController
@RequestMapping("/image")
@CrossOrigin
public class ImageController {
	
	@Autowired
	private ImageService imageService;
	
	@RequestMapping(path = "/upload/{idQuinta}", method = RequestMethod.POST, consumes = { MediaType.MULTIPART_FORM_DATA_VALUE })
	public ResponseEntity<String> uplaodImage(@RequestParam("imageFile") MultipartFile file, @PathVariable Long idQuinta) throws IOException {
 		System.out.println("Original Image Byte Size - " + file.getBytes().length);
		ImageModel img = new ImageModel(file.getOriginalFilename(), file.getContentType(),file.getBytes(), idQuinta);
		imageService.guardarImagen(img);
		return new ResponseEntity<String>(HttpStatus.OK);
	}
	
	
	@GetMapping("/{idQuinta}")
	public ImageModel getImage(@PathVariable Long idQuinta) throws IOException {
		final Optional<ImageModel> retrievedImage = imageService.findByQuinta(idQuinta);
		ImageModel img = new ImageModel(retrievedImage.get().getName(), retrievedImage.get().getType(),retrievedImage.get().getPicByte(),idQuinta);
		return img;
	}
	

}
