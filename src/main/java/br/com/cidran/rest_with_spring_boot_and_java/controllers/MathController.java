package br.com.cidran.rest_with_spring_boot_and_java.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.cidran.rest_with_spring_boot_and_java.exceptions.ResourceNotFoundException;
import br.com.cidran.rest_with_spring_boot_and_java.services.MathService;

@RestController
@RequestMapping("/math")
public class MathController {
	
	@Autowired
	MathService mathService;
	
	@GetMapping("/sum/{numberOne}/{numberTwo}")
	public Double sum(
			@PathVariable String numberOne, 
			@PathVariable String numberTwo) throws Exception {
		
		return mathService.sum(numberOne, numberTwo);
	}
	
	@GetMapping("/sub/{numberOne}/{numberTwo}")
	public Double sub(
			@PathVariable String numberOne, 
			@PathVariable String numberTwo) throws Exception {
		
		return mathService.sub(numberOne, numberTwo);
	}
}
