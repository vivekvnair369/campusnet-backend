package com.campusnet.dto.joinrequest;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateJoinRequestRequest {
    @NotBlank(message = "Message cannot be blank")
    private String message;

    private List<String> requestedSkills;
    private String requestedRole;
    private Integer requestedRoleIndex;
}
