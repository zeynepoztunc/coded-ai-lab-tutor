package com.example.coded.service;
import com.example.coded.dto.UserDTO;
import com.example.coded.model.User;
import com.example.coded.model.Instructor;
import com.example.coded.model.University;
import com.example.coded.dto.InstructorDto;
import com.example.coded.exception.NotFoundException;
import com.example.coded.repository.UniversityRepository;
import com.example.coded.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
public class UserService {
    private final UserRepository userRepository;
    //private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final UniversityRepository universityRepository;


    @Autowired
    public UserService(UserRepository userRepository,UniversityRepository universityRepository) {
        this.userRepository = userRepository;
        this.universityRepository = universityRepository;
        //this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }
    public User addUser(User user){
        return userRepository.save(user);
    }
    public List<User> listAllUsers(){
        return userRepository.findAll();
    }

    public User updateUser(User user){
        // Make sure the updatedStop object has a valid ID
        if (user.getId() == null) {
            throw new IllegalArgumentException("Updated user must have a valid ID.");
        }
        // Check if the stop exists in the database
        if (userRepository.existsById(user.getId())) {
            return userRepository.save(user);
        } else {
            throw new NotFoundException("User with ID " + user.getId() + " is not found.");
        }

    }
    public void deleteUser(Long id){
        User user= userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User with given id is not found"));

        userRepository.delete(user);
    }
    public User findUserById(Long id){
        return (User) userRepository.findById(id).orElseThrow(() -> new NotFoundException("User with given id is not found"));
    }
    public UserDTO getUserDetails(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found with ID: " + userId));
        return convertToUserDTO(user);
    }
    public UserDTO convertToUserDTO(User user) {
        List<String> courseNames = user.getCourses().stream()
                .map(course -> course.getCourseName())
                .collect(Collectors.toList());

        UserDTO userDTO = new UserDTO();
        userDTO.setId(user.getId());
        userDTO.setName(user.getName());
        userDTO.setSurname(user.getSurname());
        userDTO.setEmail(user.getEmail());
        userDTO.setPassword(user.getPassword()); // Be cautious with exposing passwords
        userDTO.setDepartment(user.getDepartment());
        userDTO.setUniversityId(user.getUniversity().getId());
        userDTO.setUniversityName(user.getUniversity().getName());
        userDTO.setCourseNames(courseNames);
        userDTO.setSchool_id(user.getSchool_id());

        return userDTO;
    }


    public User signUpInstructor(InstructorDto instructorDto) {
        Instructor instructor = new Instructor();
        System.out.println("uni id is: "+ instructorDto.getUniversity_id());
        System.out.println("instructor name is: "+ instructorDto.getName());
        instructor.setName(instructorDto.getName());
        instructor.setSurname(instructorDto.getSurname());
        instructor.setEmail(instructorDto.getEmail());
        //instructor.setPassword(bCryptPasswordEncoder.encode(instructorDto.getPassword()));
        instructor.setPassword(instructorDto.getPassword());
        instructor.setSchool_id(instructorDto.getSchool_id());
        instructor.setDepartment(instructorDto.getDepartment());

        // Find the University entity by ID
        University university = universityRepository.findById(instructorDto.getUniversity_id())
                .orElseThrow(() -> new EntityNotFoundException("University not found with ID: " + instructorDto.getUniversity_id()));

        instructor.setUniversity(university);
        instructor.setAddedBy("signup_process");
        return userRepository.save(instructor);
    }



    public List<UserDTO> getInstructors() {
        List<User> instructors = userRepository.findByUserType("INSTRUCTOR");
        return instructors.stream().map(this::convertToDto).collect(Collectors.toList());
    }

    public List<UserDTO> getTAs() {
        List<User> TAs = userRepository.findByUserType("TA");
        return TAs.stream().map(this::convertToDto).collect(Collectors.toList());
    }

    private UserDTO convertToDto(User user) {
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setSurname(user.getSurname());
        // Exclude password from DTO
        dto.setDepartment(user.getDepartment());
        if (user.getUniversity() != null) {
            dto.setUniversityId(user.getUniversity().getId());
            dto.setUniversityName(user.getUniversity().getName());
        }
        dto.setSchool_id(user.getSchool_id());
        return dto;
    }


}