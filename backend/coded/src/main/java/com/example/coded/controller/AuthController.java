package com.example.coded.controller;
import com.example.coded.auth.AuthResponse;
import com.example.coded.model.Instructor;
import com.example.coded.model.University;
import com.example.coded.model.Department;
import com.example.coded.payload.request.SignupRequest;
import com.example.coded.payload.response.MessageResponse;
import com.example.coded.repository.DepartmentRepository;
import com.example.coded.repository.UniversityRepository;
import com.example.coded.security.jwt.JwtUtils;
import com.example.coded.repository.UserRepository;
import com.example.coded.payload.response.JwtResponse;
import com.example.coded.dto.CustomAuthenticationException;
import com.example.coded.dto.LoginRequest;
import com.example.coded.exception.NotFoundException;
import com.example.coded.security.services.UserDetailsImpl;
import com.example.coded.service.AuthenticationService;
import com.example.coded.model.User;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.naming.AuthenticationException;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/auth")
public class AuthController {
    private final AuthenticationService authService;

    @Autowired
    AuthenticationManager authenticationManager;

    //@Autowired
    //RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UniversityRepository universityRepository;

    @Autowired
    UserRepository userRepository;

    @Autowired
    DepartmentRepository departmentRepository;

    @Autowired
    PasswordEncoder encoder;

    @Autowired
    JwtUtils jwtUtils;

    public AuthController(AuthenticationService authService) {
        this.authService = authService;
    }

   /* @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        try {
            System.out.println("Received login request for self: " + loginRequest.getEmail());
            System.out.println("Received password: " + loginRequest.getPassword());

            String token = authService.authenticate(loginRequest.getEmail(), loginRequest.getPassword());

            System.out.println("Authentication successful for self: " + loginRequest.getEmail());

            return ResponseEntity.ok(new AuthResponse(token));
        } catch (CustomAuthenticationException e) {
            System.out.println("Authentication failed for self: " + loginRequest.getEmail());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new CustomAuthenticationException("Authentication failed"));
        } catch (NullPointerException e) {
            e.printStackTrace();
            // Handle the case where user.getPassword() or password is null
            System.out.println("Authentication failed due to NullPointerException for self: " + loginRequest.getEmail());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new CustomAuthenticationException("Authentication failed"));
        }
    }*/

    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtUtils.generateJwtToken(authentication);

        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

        String userType = userDetails.getUserType();

        return ResponseEntity.ok(new JwtResponse(jwt,
                userDetails.getId(),
                userDetails.getEmail(),
                userType)); // Adjust JwtResponse constructor as needed
    }
    /*@PostMapping("/signup")
    public ResponseEntity<?> registerInstructor(@Valid @RequestBody SignupRequest signUpRequest) {
        if (userRepository.existsByEmail(signUpRequest.getEmail())) {
            return ResponseEntity.badRequest().body(new MessageResponse("Error: Email is already in use!"));
        }



        Instructor instructor = new Instructor();
        instructor.setName(signUpRequest.getName());
        instructor.setSurname(signUpRequest.getSurname());
        instructor.setEmail(signUpRequest.getEmail());
        instructor.setPassword(passwordEncoder.encode(signUpRequest.getPassword()));
        instructor.setSchool_id(signUpRequest.getSchool_id());

        Department department = departmentRepository.findById(signUpRequest.getDepartment())
                .orElseThrow(() -> new EntityNotFoundException("Department not found with ID: " + signUpRequest.getDepartment()));
        instructor.setDepartment(department.getName());

        University university = universityRepository.findById(signUpRequest.getUniversity_id())
                .orElseThrow(() -> new EntityNotFoundException("University not found with ID: " + signUpRequest.getUniversity_id()));
        instructor.setUniversity(university);
        instructor.setAddedBy("signup_process");

        userRepository.save(instructor);

        return ResponseEntity.ok(new MessageResponse("Instructor registered successfully!"));
    }*/
    @PostMapping("/signup")
    public ResponseEntity<?> registerInstructor(@Valid @RequestBody SignupRequest signUpRequest) {
        if (userRepository.existsByEmail(signUpRequest.getEmail())) {
            return ResponseEntity.badRequest().body(new MessageResponse("Error: Email is already in use!"));
        }

        // Create and save the new instructor
        Instructor instructor = new Instructor();
        instructor.setName(signUpRequest.getName());
        instructor.setSurname(signUpRequest.getSurname());
        instructor.setEmail(signUpRequest.getEmail());
        instructor.setPassword(passwordEncoder.encode(signUpRequest.getPassword()));
        instructor.setSchool_id(signUpRequest.getSchool_id());
        Department department = departmentRepository.findById(signUpRequest.getDepartment())
                .orElseThrow(() -> new EntityNotFoundException("Department not found with ID: " + signUpRequest.getDepartment()));
        instructor.setDepartment(department.getName());

        University university = universityRepository.findById(signUpRequest.getUniversity_id())
                .orElseThrow(() -> new EntityNotFoundException("University not found with ID: " + signUpRequest.getUniversity_id()));
        instructor.setUniversity(university);
        instructor.setAddedBy("signup_process");
        userRepository.save(instructor);

        // Authenticate the newly created user to generate JWT
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(signUpRequest.getEmail(), signUpRequest.getPassword()));

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtUtils.generateJwtToken(authentication);

        // Assuming UserDetailsImpl contains necessary user details and it's the principal in your authentication object
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        String userType = userDetails.getUserType();

        // Return the JWT token and user details in the response
        return ResponseEntity.ok(new JwtResponse(jwt,
                userDetails.getId(),
                userDetails.getEmail(),
                userType)); // Adjust this constructor based on your JwtResponse class
    }


}
