package com.jsp.Springboot_CRUD.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity
@Data
//if we used data no need to use getters and setters
public class Student {
		@Id
		@GeneratedValue(strategy= GenerationType.IDENTITY)
		private int id;
		
		@NotBlank(message="Name Should bot be Empty")
		@Size(min=2,max=20,message="Name Should have min 2 and max 20")
		private String name;
		
		@NotNull(message ="Age should not bre null")
		@Positive(message="Age Should be positive")
		@Min(value=18)
		private int age;
		
		@Email(message="Email should be in proper format")
		@Pattern(regexp="^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$\r\n")
		private String email;
		
		@NotBlank(message="Name Should bot be Empty")
		private String password;
		
		@Pattern(regexp="^[0-9]{10}$")
		private String mob;
		
		
}
