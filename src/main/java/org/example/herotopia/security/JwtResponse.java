package org.example.herotopia.security;

import lombok.Getter;
import lombok.Setter;
import org.example.herotopia.entity.User;
@Getter
@Setter
public class JwtResponse {
    private User user;
    private String jwtToken;

    public JwtResponse(User user, String jwtToken) {
        this.user = user;
        this.jwtToken = jwtToken;
    }
}