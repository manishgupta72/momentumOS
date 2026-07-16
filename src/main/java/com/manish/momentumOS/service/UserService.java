package com.manish.momentumOS.service;

import com.manish.momentumOS.dto.request.UserRequest;
import com.manish.momentumOS.dto.response.UserResponse;
import com.manish.momentumOS.entity.UserEntity;
import com.manish.momentumOS.exception.DuplicateResourceException;
import com.manish.momentumOS.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;


@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public UserResponse createUser(UserRequest request) {
        log.info("create user logs with email{}", request.getEmail());

        //check duplicate email
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email Id already exists");
        }


        UserEntity user = new UserEntity();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setRole(request.getRole());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        UserEntity savedUser = userRepository.save(user);

        return UserResponse.builder()
                .id(savedUser.getId())
                .name(savedUser.getName())
                .email(savedUser.getEmail())
                .role(savedUser.getRole())
                .enabled(savedUser.getEnabled())
                .build();

    }

    public UserResponse updateUser(UserRequest request, @PathVariable Long id){
        log.info("update user logs with email{}", request.getEmail());

        UserEntity user = userRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("User not found"));

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setRole(request.getRole());
        user.setEnabled(request.getEnabled());

        UserEntity updatedUser = userRepository.save(user);

        return UserResponse.builder()
                .id(updatedUser.getId())
                .name(updatedUser.getName())
                .email(updatedUser.getEmail())
                .role(updatedUser.getRole())
                .enabled(updatedUser.getEnabled())
                .build();

    }

    public UserResponse getUserById(Long id) {
        log.info("fetching the used by ID:{}",id);
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return UserResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .name(user.getName())
                .role(user.getRole())
                .enabled(user.getEnabled())
                .build();

    }

    public List<UserResponse> getAllUsers() {

        log.info("fetching all users");

        return userRepository.findAll()
                .stream()
                .map(user -> UserResponse.builder()
                        .id(user.getId())
                        .email(user.getEmail())
                        .name(user.getName())
                        .role(user.getRole())
                        .enabled(user.getEnabled())
                        .build()
                )
                .toList();
    }

    public void deleteUserById(@PathVariable Long id) {
        log.info("user deleted with ID:{}", id);
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        userRepository.delete(user);

        log.info("User deleted successfully id:{}", user.getId());
    }

}
