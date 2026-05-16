package Sentinel.com.example.demo.service;

import Sentinel.com.example.demo.entity.User;
import Sentinel.com.example.demo.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    @Autowired
    private final UserRepository userRepository;

    private final BCryptPasswordEncoder  passwordEncoder= new BCryptPasswordEncoder();
    public User registerUser(User user) {
        System.out.println("Service started ✅");
        if(userRepository.findByUsername(user.getUsername()).isPresent()){
            throw new RuntimeException("Username is already in use");
        }
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);
        user.setRole("ROLE_USER");
        return userRepository.save(user);
    }
}
