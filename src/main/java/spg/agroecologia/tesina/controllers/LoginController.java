package spg.agroecologia.tesina.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import spg.agroecologia.tesina.dtos.LoginDTO;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.services.LoginService;
import spg.agroecologia.tesina.validations.LoginValidation;

@Slf4j
@RestController
@RequestMapping("/login")
public class LoginController {
	
	@Autowired
	private LoginService loginService;
	
	@Autowired
	private LoginValidation loginValidation;
	
	@ApiOperation(value = "Login con usuario y contraseña")
	@PostMapping("/")
	public ResponseEntity<Boolean> login(@RequestBody LoginDTO login) throws BadRequestExc {
		log.info("Request received for POST [/login/]");
		this.loginValidation.validateLogin(login);
		Boolean logueado = this.loginService.login(login);
		return new ResponseEntity<Boolean>(logueado, HttpStatus.OK);
	}

}
