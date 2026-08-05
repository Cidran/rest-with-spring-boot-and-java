package br.com.cidran.rest_with_spring_boot_and_java.services;

import org.springframework.stereotype.Service;

import br.com.cidran.rest_with_spring_boot_and_java.exceptions.ResourceNotFoundException;

@Service
public class MathService {
	
	public Double sum(String numberOne, String numberTwo) {
		if(!isNumeric(numberOne) || !isNumeric(numberTwo)) throw new ResourceNotFoundException("Value is not a number.");
		return convertToDouble(numberOne) + convertToDouble(numberTwo);
	}
	
	public Double sub(String numberOne, String numberTwo) {
		if(!isNumeric(numberOne) || !isNumeric(numberTwo)) throw new ResourceNotFoundException("Value is not a number.");
		return convertToDouble(numberOne) - convertToDouble(numberTwo);
	}
	
	private Double convertToDouble(String number) {
		number = number.replace(",", ".");
		return Double.parseDouble(number);
	}

	private boolean isNumeric(String strNumber) {
		if(strNumber == null || strNumber.isEmpty()) throw new ResourceNotFoundException("Value is not a number.");
		
		String number = strNumber.replace(",", ".");
		return number.matches("[-+]?[0-9]*\\.?[0-9]+");
	}
}
