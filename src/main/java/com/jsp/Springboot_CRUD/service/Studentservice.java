
package com.jsp.Springboot_CRUD.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.jsp.Springboot_CRUD.Entity.Student;
import com.jsp.Springboot_CRUD.repository.StudentRepo;
import java.util.List;
import java.util.Optional;

@Service
public class Studentservice {

    @Autowired
    StudentRepo repo;

    public Student saveStudent(Student s) {
        return repo.save(s);
    }
    
    public List<Student> saveAllStudent( List<Student> s){
    	return repo.saveAll(s);
    }
    
    public Student findById(int Id) {
    	Optional<Student> s=repo.findById(Id);
    	if(s.isPresent()) {
    		return s.get();
    	}
    	return null;
    }
    
    public List<Student> findAll() {
        return repo.findAll();
    }
    
    public Student update(Student s){
    	return repo.save(s);
    }
    
    public Student partialupdate(int id,Student editedData) {
    	Student existing=findById(id);
    	existing.setAge(editedData.getAge());
    	existing.setName(editedData.getName());
    	return repo.save(existing);
    }
    
    public void deleteById(int id) {
    	repo.deleteById(id);
    	//return "Student Data deleted";
    }
    
    public void delete(int id) {
    	Student s=findById(id);
    	repo.delete(s);
    }
    
    public void deleteAll() {
    	repo.deleteAll();
    }
    
    public List<Student> findByname(String name) {
    return 	repo.findByname(name);
    }
    
    public List<Student> findByage(int min,int max){
    	return repo.findByage(min, max);
    }
}
