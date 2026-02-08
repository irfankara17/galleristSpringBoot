package com.irfankara.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.function.Function;

@Service
public class JwtService {

    public static final String SECRET_KEY = "3jFWGwVRYU9zPhA4hEHaYby5UaUW2hCIrrtPd7TUHz0=";

    public String generateToken(UserDetails userDetails){
        return Jwts.builder()
                .setSubject(userDetails.getUsername())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+ 1000*60*60*2))
                .signWith(getKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    public <T>  T exportToken(String token , Function<Claims,T> claimsTFunction){
        Claims claims = getClaims(token);
       return claimsTFunction.apply(claims);
    }


    public Claims getClaims(String token){
           Claims claims = Jwts.parserBuilder()
                    .setSigningKey(getKey())
                    .build()
                    .parseClaimsJws(token).getBody();

           return claims;

    }

    public String getUserNameByToken(String token){ // tokenın içinden sahibini bulmamızı sağlar.
        return exportToken(token, Claims::getSubject);
    }

    public boolean isTokenValid(String token){
         Date exprieDate = exportToken(token, Claims::getExpiration);
         return new Date().before(exprieDate);
    }

    public Key getKey(){
        byte[] bytes = Decoders.BASE64.decode(SECRET_KEY);
        return Keys.hmacShaKeyFor(bytes);
    }

}

