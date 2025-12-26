package com.example.EmployeeService.Service;


import com.example.EmployeeService.Model.Users;
import com.example.EmployeeService.Repository.UserDetailsRepository;
import com.example.EmployeeService.dto.RegisterUserRequest;
import com.example.EmployeeService.dto.RegisterUserResponse;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {


    private final UserDetailsRepository userDetailsRepository;

    private final PasswordEncoder passwordEncoder;

    public UserService(UserDetailsRepository userDetailsRepository, PasswordEncoder passwordEncoder) {
        this.userDetailsRepository = userDetailsRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public RegisterUserResponse registerUser(RegisterUserRequest registerUserRequest){
        if(userDetailsRepository.findByUsername(registerUserRequest.getUsername()).isPresent()){
            throw new RuntimeException("Username already exists : " + registerUserRequest.getUsername());
        }
        Users users = new Users();
        users.setUsername(registerUserRequest.getUsername());
        users.setPassword(passwordEncoder.encode(registerUserRequest.getPassword()));
        users.setRole(registerUserRequest.getRole());
        Users savedUser = userDetailsRepository.save(users);
        return new RegisterUserResponse(savedUser.getId(),savedUser.getUsername(),savedUser.getRole().name());
    }
}
