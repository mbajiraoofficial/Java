package com.sample;

import jakarta.persistence.*;
import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Table(name = "users")
@Entity
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
//	@Column(name="name",length = 50,nullable = false,unique = true)
	private String name;
	
	private String email;
	
	private String city;
	
	@Transient
	public float test;
	
}
