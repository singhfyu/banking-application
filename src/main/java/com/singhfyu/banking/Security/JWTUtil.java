package com.singhfyu.banking.Security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JWTUtil {
    private final String SECRET_KEY = "aVeryLongRandomSecretKeyThatIsSecured123456";  //used to sign and verify JWT

    public String generateToken(String username){
        return Jwts.builder()
                .setSubject(username)  //who is the user
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+1000*60*60)) //token valid for one hour
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)
                .compact();
    }
}
