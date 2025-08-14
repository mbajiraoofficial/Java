package com.sample.Services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sample.Models.User;
import com.sample.Repos.UsersRepo;

@Service
public class UsersServiceImpl implements UsersService {
	
	@Autowired
	UsersRepo repo;

	@Override
	public User Create(User user) {
		return repo.save(user);
	}

	@Override
	public Optional<User> GetById(long id) {
		return repo.findById(id);
	}

	@Override
	public Iterable<User> GetAll() {
		return repo.findAll();
	}

	@Override
	public User Update(User user) {
		return repo.save(user);
	}

	@Override
	public void Delete(long id) {
		repo.deleteById(id);

	}

}
