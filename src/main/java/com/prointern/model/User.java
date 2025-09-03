package com.prointern.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@Data
@Entity
public class User{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Pattern(regexp="^[A-Z][a-z]{2,11}( [A-Z][a-z]{2,11})*$")
	private String name;
	
//	@Column(nullable = false,unique = true)
	@Pattern(regexp = "[a-z0-9+._]+@[a-z]+[0-9]*[a-z.]*\\.[a-z]{2,3}",flags = Pattern.Flag.CASE_INSENSITIVE)
	private String email;
	
	@Pattern(regexp="(?=.*[a-z])(?=.*[A-z])(?=.*\\d)(?=.*[!@#$%?^&*.])[a-zA-Z\\d!@#$%?^&*.]{5,15}",message = "Password should contain atleast one uppcase,lowercase,digit,special character(!@#$%^&?*.).")
//	@Size(min = 6, max = 12, message = "Password length should be between 6 to 12 letters.")
	private String password;
}
