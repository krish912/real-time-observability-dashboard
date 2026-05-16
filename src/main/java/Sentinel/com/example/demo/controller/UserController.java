package Sentinel.com.example.demo.controller;

import Sentinel.com.example.demo.entity.User;
import Sentinel.com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
     private final UserService userService;


     @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user){
         try{
             User savedUser = userService.registerUser(user);
             return ResponseEntity.ok("User registered with ID: " + savedUser.getId());
         }
         catch (Exception e) {
             return ResponseEntity.badRequest().body(e.getMessage());
         }

     }
}
