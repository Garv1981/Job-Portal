package com.job_portal.user_service.service;

//public class UserService {
//}

import com.job_portal.user_service.dto.*;
import com.job_portal.user_service.entity.User;
//import com.job_portal.user_service.mapper.UserMapper;
import com.job_portal.user_service.mapper.UserMapper;
import com.job_portal.user_service.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

//@Service
//public class UserService {
//
////    private final UserRepository repo;
////
////    public UserService(UserRepository repo) {
////        this.repo = repo;
////    }
//
//    private final UserRepository repo;
//    private final UserMapper mapper;
//
//    public UserService(UserRepository repo, UserMapper mapper) {
//        this.repo = repo;
//        this.mapper = mapper;
//    }
//
////    public User create(UserRequest req) {
////        User user = new User();
////        user.setName(req.getName());
////        user.setEmail(req.getEmail());
////        user.setPhone(req.getPhone());
////        return repo.save(user);
////    }
//public UserResponse create(UserRequest request) {
//
//    if (repo.existsByEmail(request.getEmail())) {
//        throw new RuntimeException("User already exists with this email");
//    }
//    // DTO → Entity
//    User user = mapper.mapToEntity(request);
//
//    // Save
//    User saved = repo.save(user);
//
//    // Entity → DTO
//    return mapper.mapToResponse(saved);
//}
//
//    public User getByEmail(String email) {
//        return repo.findByEmail(email).orElseThrow();
//    }
//}

@Service
public class UserService {

    private final UserRepository repo;
    private final UserMapper userMapper;
    private final BCryptPasswordEncoder encoder;

    public UserService(UserRepository repo,
                       BCryptPasswordEncoder encoder,UserMapper userMapper) {
        this.repo = repo;
        this.encoder = encoder;
        this.userMapper=userMapper;
    }

    // 🔹 REGISTER
    public String register(RegisterRequest req) {

        if (repo.findByEmail(req.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setName(req.getName());
        user.setEmail(req.getEmail());
        user.setPassword(encoder.encode(req.getPassword()));
        user.setRole(req.getRole());
        user.setPhone(req.getPhone());

        repo.save(user);

        return "User Registered Successfully";
    }

    // 🔹 FOR AUTH SERVICE
    public UserAuthResponse getUserForAuth(String email) {

        User user = repo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserAuthResponse  res = new UserAuthResponse ();
        res.setId(user.getId());
        res.setEmail(user.getEmail());
        res.setPassword(user.getPassword());
        res.setRole(user.getRole());
//        res.setEmailVerified(user.isEmailVerified());
        return res;
    }


public UserResponse getUserProfile(String email) {

    User user = repo.findByEmail(email)
            .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "User not found"
            ));
    return userMapper.mapToResponse(user); // ✅ NO password
}

    public UserResponse updateUserProfile(String email, UserRequest req) {

        User user = repo.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"
                ));
        System.out.println("email-after: "+email);
        // 🔥 Only update allowed fields
        if (req.getName() != null) {
            user.setName(req.getName());
        }

        if (req.getPhone() != null) {
            user.setPhone(req.getPhone());
        }

        repo.save(user);

        return userMapper.mapToResponse(user);
    }

    public boolean existsByEmail(String email) {
        return repo.existsByEmail(email);
    }

    public void resetPassword(String email, String password) {

        User user = repo.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"
                ));

        user.setPassword(password);

        repo.save(user);
    }
}