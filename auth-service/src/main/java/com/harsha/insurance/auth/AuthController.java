package com.harsha.insurance.auth;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
 @Value("${app.jwt.secret}") private String secret;
 @Value("${app.jwt.expiration-ms}") private long expiry;
 @Value("${app.auth.username}") private String username;
 @Value("${app.auth.password}") private String password;
 record LoginRequest(String username,String password){}
 @PostMapping("/login") public ResponseEntity<?> login(@RequestBody LoginRequest request){
  if(request.username()==null || request.password()==null ||
     !(request.username().equals(username) && request.password().equals(password))){
   return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message","Invalid username or password"));
  }
  SecretKey key=Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
  Date now=new Date(), exp=new Date(now.getTime()+expiry);
  String token=Jwts.builder().subject(request.username()).issuedAt(now).expiration(exp).signWith(key).compact();
  return ResponseEntity.ok(Map.of("token",token,"tokenType","Bearer","expiresInMs",expiry,"username",request.username()));
 }
 @GetMapping("/health") public Map<String,String> health(){return Map.of("status","Auth service running");}
}
