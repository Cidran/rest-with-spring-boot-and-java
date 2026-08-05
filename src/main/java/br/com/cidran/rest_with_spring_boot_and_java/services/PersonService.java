package br.com.cidran.rest_with_spring_boot_and_java.services;

import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.cidran.rest_with_spring_boot_and_java.exceptions.ResourceNotFoundException;
import br.com.cidran.rest_with_spring_boot_and_java.model.Person;
import br.com.cidran.rest_with_spring_boot_and_java.repositories.PersonRepository;

@Service
public class PersonService {

	private Logger logger = Logger.getLogger(PersonService.class.getName());
	
	@Autowired
	PersonRepository repository;
	
	public List<Person> findAll() {
		logger.info("Finding all persons!");
		return repository.findAll();
	}
	
	public Person findById(Long id) {
		logger.info("Finding one person!");
		Optional<Person> obj = Optional.of(repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Not found person!")));
		return obj.get();
	}
	
	public Person create(Person person) {
		logger.info("Creating one person!");
		repository.save(person);
		return person;
	}
	
	public Person update(Person person) {
		logger.info("Updating one person!");
		Person entity = repository.findById(person.getId()).orElseThrow(() -> new ResourceNotFoundException("Person not found!"));
		
		entity.setFirstName(person.getFirstName());
		entity.setLastName(person.getLastName());
		entity.setGender(person.getGender());
		entity.setAddress(person.getAddress());
		
		return repository.save(entity);
	}
	
	public void delete(Person person) {
		logger.info("Deleting one person!");
		Person entity = repository.findById(person.getId()).orElseThrow(() -> new ResourceNotFoundException("Person not found!"));
		repository.delete(entity);
	}
}
