package com.sample.Services;

import java.util.Optional;

import com.sample.Models.User;

public interface UsersService {
	User Create(User user);
	Optional<User> GetById(long id);
	Iterable<User> GetAll();
	User Update(User user);
	void Delete(long id);
}
