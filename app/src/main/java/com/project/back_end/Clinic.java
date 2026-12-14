package com.project.back_end;

import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.jwt.*;
import com.project.back_end.services.TokenService;

@SpringBootApplication
public class Clinic {
    public static void main(String[] args) { SpringApplication.run(Clinic.class,args); }
    @Bean BCryptPasswordEncoder encoder(){return new BCryptPasswordEncoder();}
    @Bean JwtDecoder decoder(TokenService service){
        return NimbusJwtDecoder.withSecretKey(service.getSigningKey()).build();
    }
    @Bean SecurityFilterChain filter(HttpSecurity http) throws Exception {
        return http.csrf(c->c.disable())
            .sessionManagement(c->c.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(c->c.requestMatchers("/","/index.html","/api/login","/error").permitAll()
                .requestMatchers("/api/**").authenticated().anyRequest().denyAll())
            .oauth2ResourceServer(c->c.jwt(j->{})).build();
    }
}
