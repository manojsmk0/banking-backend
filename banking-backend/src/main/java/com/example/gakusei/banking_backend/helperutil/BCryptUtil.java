package com.example.gakusei.banking_backend.helperutil;

import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Component;

@Component
public class BCryptUtil {
    public String hashToken(String token) {
        return BCrypt.hashpw(token, BCrypt.gensalt());
    }
    public boolean verifyToken(String rawToken,String hashedToken){
        return BCrypt.checkpw(rawToken,hashedToken);
    }
}
