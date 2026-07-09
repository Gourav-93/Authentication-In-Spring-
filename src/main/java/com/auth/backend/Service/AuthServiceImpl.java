package com.auth.backend.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.auth.backend.DTO.LoginRequest;
import com.auth.backend.DTO.RegisterRequest;
import com.auth.backend.Model.UserModel;
import com.auth.backend.Repository.UserRepository;


@Service
public class AuthServiceImpl implements AuthService {

   @Autowired
   private UserRepository userRepository;

   @Autowired
   private PasswordEncoder passwordEncoder;

   @Override
   public String register(RegisterRequest request) {
     
    if(userRepository.existsByEmail(request.getEmail())) {
        return "Email already exists";
    }

    UserModel user = new UserModel();
    user.setUsername(request.getName());
    user.setEmail(request.getEmail());
    user.setPassword(passwordEncoder.encode(request.getPassword()));    userRepository.save(user);
    return "User registered successfully";

   }    

    @Override
    public String login(LoginRequest request) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
