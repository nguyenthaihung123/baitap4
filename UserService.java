package com.example.sitemesh.service;


import com.example.sitemesh.model.User;
import com.example.sitemesh.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.Optional;


@Service
public class UserService {
@Autowired
private UserRepository repo;


public Optional<User> findByUsername(String username){
return repo.findByUsername(username);
}


public User save(User u){
return repo.save(u);
}
}