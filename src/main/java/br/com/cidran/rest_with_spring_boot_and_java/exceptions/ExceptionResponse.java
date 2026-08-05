package br.com.cidran.rest_with_spring_boot_and_java.exceptions;

import java.time.LocalDateTime;

public record ExceptionResponse(LocalDateTime timestamp, String message, String details) {
	
}
