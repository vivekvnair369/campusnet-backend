package com.campusnet.dto.auth;

import com.campusnet.dto.user.UserResponse;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponse {
    private String token;
    private UserResponse user;
}
