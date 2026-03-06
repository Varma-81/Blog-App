package com.ibm.blogapp.securtiy;

import java.util.Date;

import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

@Service
public class JWTService {

	// TODO :MOVE THE KEY TO SEPARATE FILE
	private static final String JWT_KEY = "khifqhwihiobfqkjbjkbjkfbiubq";
	
	private Algorithm  algorithm = Algorithm.HMAC256(JWT_KEY);
	
	public String createJwt(Long userId) {
		return JWT.create()
				.withSubject(userId.toString())
				.withIssuedAt(new Date())
				.sign(algorithm);
	}
	
	public Long retrieveUserId(String jwtString) {

        var verifier = JWT.require(algorithm).build();
        var decodedJWT = verifier.verify(jwtString);
        System.out.println(decodedJWT.getPayload());
        System.out.println(decodedJWT.getSubject());
        return Long.valueOf(decodedJWT.getSubject());
    }
}
