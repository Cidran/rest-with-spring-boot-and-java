package br.com.cidran.rest_with_spring_boot_and_java.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.cidran.rest_with_spring_boot_and_java.model.Person;
import br.com.cidran.rest_with_spring_boot_and_java.services.PersonService;

@RestController()
@RequestMapping("/person")
public class PersonController {

	@Autowired
	private PersonService personService;
	
	@GetMapping("/{id}")
	public Person findById(@PathVariable Long id) {
		return personService.findById(id);
	}
	
	@GetMapping("/all")
	public List<Person> findAll() {
		return personService.findAll();
	}
	
	@PostMapping("/create")
	public Person create(@RequestBody Person person) {
		return personService.create(person);
	}
	
	@PutMapping("/update")
	public Person update(@RequestBody Person person) {
		return personService.update(person);
	}
	
	@DeleteMapping("/delete")
	public void delete(@RequestBody Person person) {
		personService.delete(person);
	}
}
