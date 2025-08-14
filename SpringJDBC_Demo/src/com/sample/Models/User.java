package com.sample.Models;

import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class User {
	private int id;
	private String name;
	private String city;
	private String mobile;
}
