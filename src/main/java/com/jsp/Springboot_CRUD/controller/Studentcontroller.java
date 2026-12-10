package com.jsp.Springboot_CRUD.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.Springboot_CRUD.Entity.Student;

import com.jsp.Springboot_CRUD.service.Studentservice;

import jakarta.validation.Valid;



@RestController
public class Studentcontroller {


	@Autowired
	Studentservice service;
	
	@PostMapping("/save")
	public Student save(@Valid @RequestBody Student s) {
		return service.saveStudent(s);
		
	}
	
	@PostMapping("/saveall")
	public List<Student> saveAll(@RequestBody List<Student>s){
    	return service.saveAllStudent(s);
	}
	
	@GetMapping("/find/{id}")
		public Student findById(@PathVariable int id) {
			return service.findById(id);
		}
	
	@GetMapping("/findall")
	public List<Student> findAll() {
	    return service.findAll();
	}
	
	@PutMapping("/update")
	public Student update(@RequestBody Student s) {
		return service.update(s);
	}
	
	@PatchMapping("/partial/{id}")
	public Student update(@PathVariable int id,@RequestBody Student s) {
		return service.partialupdate(id,s);
	}
	
	@DeleteMapping("/delete/{id}")
		public void deleteByid(@PathVariable int id) {
			service.deleteById(id);
	}
	@DeleteMapping("/deleteall")
	public void deleteAll() {
		service.deleteAll();
	}
	
	@GetMapping("/findname/{name}")
	public List<Student> findByname (@PathVariable String name) {
		return service.findByname(name);
	}
	
	@GetMapping("/age/{min}/{max}")
	public List<Student> findByage (@PathVariable int min,@PathVariable int max) {
		return service.findByage(min, max);
	}
}
	
	
	


