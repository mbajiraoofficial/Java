package com.sample.Repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sample.Models.User;

@Repository
public interface UsersRepo extends JpaRepository<User, Long> {

}
