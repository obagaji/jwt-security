package com.obagaji.jwt.security.jwtSecurity;

import com.obagaji.jwt.security.models.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.security.Key;
import java.util.function.Function;

@Service
public class JwtGeneration {


 //@Value("spring.jwt-security")
   private final String keyValue="f76d1f018ef12828cd55458990200165282222c8e99cd43f61e27138f3218733";

    public String generateToken(String username)
    {
        Map<String, Object>claims = new HashMap<>();
        return createToken(claims,username);
    }
    private String createToken(Map<String, Object>claims, String username)
    {
        return Jwts.builder()
                .subject(username)
                .expiration(new Date(System.currentTimeMillis()+1000*60*30))
                .signWith(getSignKey())
                .claims(claims)
                .issuedAt(new Date(System.currentTimeMillis()))
                .issuer("jwt-security")
                .compact();
    }
    private SecretKey getSignKey()
    {
        String decodedString = new String(keyValue.getBytes(), StandardCharsets.UTF_8);
        byte[]keyBytes = Base64.getDecoder().decode(keyValue);    //BASE64.decode(keyValue);
        return Keys.hmacShaKeyFor(keyBytes);
    }
    private Claims extractAllClaims(String token)
    {
        return Jwts.parser()
                .verifyWith(getSignKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
    public <T> T extractClaim(String token, Function<Claims, T>resolver)
    {
        Claims claims = extractAllClaims(token);
        return resolver.apply(claims);
    }
    public String extractUsername(String token)
    {
        return extractClaim(token, Claims::getSubject);
    }
    public Date extractExpirationDate(String token)
    {
        return extractClaim(token, Claims::getExpiration);
    }
    private boolean isTokenExpired(String token)
    {
        return extractExpirationDate(token).before(new Date(System.currentTimeMillis()));
    }
    public boolean isTokenValid(String token, User userDetails)
    {
        return (isTokenExpired(token)&& extractUsername(token)
                .equalsIgnoreCase(userDetails.getUsername()));
    }

}
