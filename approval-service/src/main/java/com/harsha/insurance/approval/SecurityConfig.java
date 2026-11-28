package com.harsha.insurance.approval;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.*;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.filter.OncePerRequestFilter;
import javax.crypto.SecretKey;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Configuration
public class SecurityConfig {
 @Value("${app.jwt.secret}") private String secret;
 @Bean SecretKey jwtKey(){ return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)); }
 @Bean SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
   http.csrf(c->c.disable()).sessionManagement(s->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
    .authorizeHttpRequests(a->a.requestMatchers("/actuator/**").permitAll().anyRequest().authenticated())
    .addFilterBefore(new JwtFilter(jwtKey()), UsernamePasswordAuthenticationFilter.class);
   return http.build();
 }
 static class JwtFilter extends OncePerRequestFilter {
  private final SecretKey key; JwtFilter(SecretKey key){this.key=key;}
  @Override protected void doFilterInternal(HttpServletRequest req,HttpServletResponse res,FilterChain chain)throws ServletException,IOException{
   String h=req.getHeader("Authorization");
   try {
    if(h!=null && h.startsWith("Bearer ")) {
     Jwts.parser().verifyWith(key).build().parseSignedClaims(h.substring(7));
     var auth=new org.springframework.security.authentication.UsernamePasswordAuthenticationToken("api-user",null,java.util.List.of(new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_USER")));
     org.springframework.security.core.context.SecurityContextHolder.getContext().setAuthentication(auth);
    }
   } catch(Exception ex){ res.setStatus(401); res.getWriter().write("Invalid or expired JWT token"); return; }
   chain.doFilter(req,res);
  }
 }
}
