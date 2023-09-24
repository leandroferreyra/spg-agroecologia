package spg.agroecologia.tesina.handler.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import spg.agroecologia.tesina.dtos.responses.ErrorDTO;
import spg.agroecologia.tesina.exceptions.BadRequestExc;
import spg.agroecologia.tesina.exceptions.ConflictEmailExc;
import spg.agroecologia.tesina.exceptions.ResourceNotFoundExc;
import spg.agroecologia.tesina.exceptions.TokenExpiredException;


@ControllerAdvice
public class HandlerException {
	
	@ExceptionHandler(BadRequestExc.class)
	public ResponseEntity<ErrorDTO> handleBadRequestException(BadRequestExc exc, WebRequest web) {
		return new ResponseEntity<ErrorDTO>(new ErrorDTO(400, exc.getMessage(), web.getDescription(false)), HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(ConflictEmailExc.class)
	public ResponseEntity<ErrorDTO> handleConflictEmailException(ConflictEmailExc exc, WebRequest web) {
		return new ResponseEntity<ErrorDTO>(new ErrorDTO(409, exc.getMessage(), web.getDescription(false)), HttpStatus.CONFLICT);
	}
	
	@ExceptionHandler(ResourceNotFoundExc.class)
	public ResponseEntity<ErrorDTO> handleResourceNotFoundException(ResourceNotFoundExc exc, WebRequest web) {
		return new ResponseEntity<ErrorDTO>(new ErrorDTO(404, exc.getMessage(), web.getDescription(false)), HttpStatus.NOT_FOUND);
	}
	
//	@ExceptionHandler(TokenExpiredException.class)
//	public ResponseEntity<ErrorDTO> tokenExpiredException(TokenExpiredException exc, WebRequest web) {
//		return new ResponseEntity<ErrorDTO>(new ErrorDTO(401, exc.getMessage(), web.getDescription(false)), HttpStatus.UNAUTHORIZED);
//	}

}
