package com.example.rapip.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(StudentNotFoundException.class)
	@ResponseStatus(code = HttpStatus.NOT_FOUND)
	public String handle(StudentNotFoundException exception) {
		return exception.getMessage();
	}

	@ExceptionHandler(Exception.class)
	@ResponseStatus(code = HttpStatus.INTERNAL_SERVER_ERROR)
	public String handle(Exception exception) {
		return "Something went wrong: " + exception.getMessage();
	}
}
