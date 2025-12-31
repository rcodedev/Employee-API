package com.jsp.EmpApi.Exception;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class EmpExceptions {
  
	
	@ExceptionHandler(DataNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public Map<String, String> handleDatanotfound( DataNotFoundException dnf) {
		return Map.of("error",dnf.getMessage()); 
	}
	
	@ExceptionHandler(DataExistException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public Map<String, String> handleDataExist( DataExistException dnf) {
		return Map.of("error",dnf.getMessage()); 
	}
	
}

