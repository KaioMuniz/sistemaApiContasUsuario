package br.com.cotiinformatica.handlers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import br.com.cotiinformatica.domain.exceptions.ContaNaoEncontradaException;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ContaNaoEncontradaException.class)
	public ResponseEntity<Map<String, Object>> handleContaNaoCadastradaException(
			ContaNaoEncontradaException exception,
			WebRequest request
			) {
				
		var body = new HashMap<String, Object>();
		body.put("status", HttpStatus.NOT_FOUND.value());
		body.put("erro", exception.getMessage());
		
		return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
	}	
}
