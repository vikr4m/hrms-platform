package io.github.vikr4m.hrms.auth.controller;

import io.github.vikr4m.hrms.auth.dto.LoginRequest;
import io.github.vikr4m.hrms.auth.dto.LoginResponse;
import io.github.vikr4m.hrms.auth.dto.RegisterUserRequest;
import io.github.vikr4m.hrms.auth.dto.UserResponse;
import io.github.vikr4m.hrms.auth.service.UserAccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserAccountService userAccountService;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterUserRequest request){
        UserResponse response = userAccountService.register(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request){
        return userAccountService.login(request);
    }

    @GetMapping("/me")
    public String me(Authentication authentication){
        return "Authenticated as: "+authentication.getName();
    }

    @GetMapping("/admin-test")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> adminTest(){
        return ResponseEntity.ok("ADMIN access granted");
    }

    @GetMapping("/employee-read-test")
    @PreAuthorize("hasAuthority('EMPLOYEE_READ')")
    public ResponseEntity<String> employeeReadTest() {
        return ResponseEntity.ok("EMPLOYEE_READ permission granted");
    }

}
