
package com.jsp.Springboot_CRUD.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.jsp.Springboot_CRUD.Entity.Student;


public interface StudentRepo extends JpaRepository<Student, Integer> {
	
	@Query("select s from Student s where s.name=:name")
	List<Student> findByname(String name);
	
	List<Student> findByAgeGreaterThan(int age);
	
	List<Student> findByage(int min,int max);
	
	//Custom
	@Query("select s from Student s where s.age=:age And s.age>:age")
			
	List<Student> findByNameAndAgegreatherThan(@Param ("name") String name,@Param ("age")int age);
	
}
