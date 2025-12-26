package com.example.EmployeeService.Controller;


import com.example.EmployeeService.Model.Role;
import com.example.EmployeeService.Service.UserService;
import com.example.EmployeeService.dto.RegisterUserRequest;
import com.example.EmployeeService.dto.RegisterUserResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterUserResponse> createUser(@RequestBody RegisterUserRequest registerUserRequest){
        registerUserRequest.setRole(Role.USER);
        return ResponseEntity.ok(userService.registerUser(registerUserRequest));
    }

    @PostMapping("/admin/create")
    public ResponseEntity<RegisterUserResponse> createByAdmin(@RequestBody RegisterUserRequest registerUserRequest){
        RegisterUserResponse userResponse = userService.registerUser(registerUserRequest);
        return ResponseEntity.ok(userResponse);
    }
}
