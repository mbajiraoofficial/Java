package com.sample.DAO;

import java.util.List;

import com.sample.Models.User;

public interface UsersDAO {
	int Save(User user);
	int Update(User user);
	int Delete(int id);
	User getById(int id);
	List<User> getAll();
}
