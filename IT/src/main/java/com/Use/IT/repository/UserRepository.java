package com.Use.IT.repository;

import com.Use.IT.model.User;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;


public interface UserRepository  extends MongoRepository<User,String> {
    Optional<User> findByEmail(String email);
}