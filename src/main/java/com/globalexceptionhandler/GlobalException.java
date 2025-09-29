package com.globalexceptionhandler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {

	@ExceptionHandler(NameNotFoundException.class)
	public ResponseEntity<Object> rest (NameNotFoundException e){
	
		return new ResponseEntity<Object>(e.getMessage(),HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(ColorNotFoundException.class)
	public ResponseEntity<Object> color(ColorNotFoundException c) {
		return new ResponseEntity<Object>(c.getMessage(),HttpStatus.NOT_FOUND);
	}
	
}
