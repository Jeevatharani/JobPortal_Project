package com.example.ZidioJob.Security;


import java.security.Key;
import java.util.Date;

//import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtility {

    // ✅ Base64-encoded 256-bit key (do NOT use "secret_key")
    private static final String SECRET_KEY = "NDU2Z3M4RGlhNGY3c2RnNDZoa3NmNGRzZ2Y0aDMyN2Y=";

    // ✅ Decode and return the signing key
    private Key getSignKey() {
        byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    // ✅ Generate JWT token
    public String generateToken(String email) {
        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 30 )) // 30 mins
                .signWith(getSignKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    // ✅ Extract email from token
    public String extractEmail(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
    
//    public boolean validateToken(String token) {
//        try {
//            Jwts.parserBuilder()
//                .setSigningKey(getSignKey())
//                .build()
//                .parseClaimsJws(token);
//            return true;
//        } catch (ExpiredJwtException e) {
//            System.out.println("Token expired");
//            return false;
//        } catch (JwtException e) {
//            System.out.println("Invalid token");
//            return false;
//        }
//    }

    
    public boolean validateToken(String token) {
        try {
            // If expired, this will throw an exception
            Jwts.parserBuilder()
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJws(token);
            return true;
        } catch (JwtException e) {
            return false;
        }
    }

//    public String extractEmail(String token) {
//        try {
//            return Jwts.parserBuilder()
//                    .setSigningKey(getSignKey())
//                    .build()
//                    .parseClaimsJws(token)
//                    .getBody()
//                    .getSubject();
//        } catch (ExpiredJwtException e) {
//            System.out.println("Token expired");
//            return null;
//        }
//    }

//    public boolean validateToken(String token, UserDetails userDetails) {
//      String email = extractEmail(token);
//      return (email.equals(userDetails.getUsername()));
//}

	
}



//import java.util.Date;
//
//import org.springframework.stereotype.Component;
//
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.SignatureAlgorithm;
//
//@Component
//public class JwtUtility {
//
//    public final String SECRET_KEY = "secret_key";
//
//    public String generateToken(String email) {
//        return Jwts.builder()
//                .setSubject(email)
//                .setIssuedAt(new Date())
//                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60)) // Token valid for 1 minute
//                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)
//                .compact();
//    }
//
//    public String extractEmail(String token) {
//        return Jwts.parser()
//                .setSigningKey(SECRET_KEY)
//                .parseClaimsJws(token)
//                .getBody()
//                .getSubject();
//    }
    
    //public boolean validateToken(String token, UserDetails userDetails) {
//      String email = extractEmail(token);
//      return (email.equals(userDetails.getUsername()));
//}





