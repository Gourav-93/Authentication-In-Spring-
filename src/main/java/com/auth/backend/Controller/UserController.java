package com.auth.backend.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import com.auth.backend.Model.UserModel;
import com.auth.backend.Repository.UserRepository;

@RestController
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/api/users")
    public List<UserModel> getAllUsers() {
        return userRepository.findAll();
    }

    @PostMapping("/api/users")
    public UserModel createUser(@RequestBody UserModel user) {
        return userRepository.save(user);
    }

}
