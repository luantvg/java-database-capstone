package com.project.back_end.services;

import com.nimbusds.jose.jwk.source.ImmutableSecret;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;

@Service
public class TokenService {
    private final SecretKey key;
    public TokenService(@Value("${clinic.secret}") String secret){
        if(secret.length()<32) throw new IllegalArgumentException("Provide a strong JWT_SECRET");
        key=new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8),"HmacSHA256");
    }
    public SecretKey getSigningKey(){return key;}
    public Map<String,String> generateToken(String email,String role,Long id){
        Instant now=Instant.now();
        JwtClaimsSet claims=JwtClaimsSet.builder().subject(email).issuedAt(now)
            .expiresAt(now.plusSeconds(1800)).claim("role",role).claim("uid",id).build();
        var header=JwsHeader.with(MacAlgorithm.HS256).build();
        var encoder=new NimbusJwtEncoder(new ImmutableSecret<>(getSigningKey()));
        return Map.of("token",encoder.encode(JwtEncoderParameters.from(header,claims)).getTokenValue(),"role",role);
    }
}
