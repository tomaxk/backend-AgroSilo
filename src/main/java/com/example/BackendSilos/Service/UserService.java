package com.example.BackendSilos.Service;

import com.example.BackendSilos.model.User;
import com.example.BackendSilos.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User register(User user){
        if(userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("EL correo ya esta registrado");
        }
        return userRepository.save(user);
    }

    public User login(String email, String password) {
        Optional<User> userOpt = userRepository.findByEmail(email);
        if(userOpt.isPresent()) {
            User user = userOpt.get();
            if(user.getPassword().equals(password)) {
                return user;
            }
        }
        throw new RuntimeException("Credenciales invalidas");

    }

}
