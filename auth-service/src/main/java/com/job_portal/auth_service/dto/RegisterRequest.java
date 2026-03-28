//package com.job_portal.auth_service.dto;
//
//import lombok.Data;
//
////public class RegisterRequest {
////}
//
//@Data
//public class RegisterRequest {
//    private String name;
//    private String email;
//    private String password;
//    private String phone;
//    private String role;
//}

package com.job_portal.auth_service.dto;

import lombok.*;

@Data
@NoArgsConstructor   // 🔥 ADD THIS
@AllArgsConstructor  // (optional but recommended)
public class RegisterRequest {
    private String name;
    private String email;
    private String password;
    private String phone;
    private String role;
}