package com.sankalp.TasteYatra.dto.response;

import com.sankalp.TasteYatra.domain.user.Role;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AuthResponse {
    private String token;
    private Role role;
    private String name;
}
