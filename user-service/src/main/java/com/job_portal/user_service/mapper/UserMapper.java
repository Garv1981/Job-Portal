package com.job_portal.user_service.mapper;

//package com.job_portal.user_service.mapper;

import com.job_portal.user_service.dto.UserRequest;
import com.job_portal.user_service.dto.UserResponse;
import com.job_portal.user_service.entity.User;
import org.springframework.stereotype.Component;

//@Component
//public class UserMapper {
//
//    // 🔹 DTO → Entity
//    public User mapToEntity(UserRequest request) {
//        User user = new User();
//        user.setName(request.getName());
//        user.setEmail(request.getEmail());
//        user.setPhone(request.getPhone());
//        return user;
//    }
//
//    // 🔹 Entity → DTO
//    public UserResponse mapToResponse(User user) {
//        UserResponse res = new UserResponse();
//        res.setId(user.getId());
//        res.setName(user.getName());
//        res.setEmail(user.getEmail());
//        res.setPhone(user.getPhone());
//        return res;
//    }
//}

//package com.job_portal.user_service.mapper;

import com.job_portal.user_service.dto.UserResponse;
import com.job_portal.user_service.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserResponse mapToResponse(User user) {

        if (user == null) return null;

        UserResponse res = new UserResponse();
        res.setId(user.getId());
        res.setName(user.getName());
        res.setEmail(user.getEmail());
        res.setPhone(user.getPhone());
        res.setRole(user.getRole());

        return res;
    }
}
