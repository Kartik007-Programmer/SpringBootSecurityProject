package com.Group.SpringBootSecurityProject.Services;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
public class JwtService {

    private String OurSecretKey = "";
//    private static final String SECRET = "myverystrongsecretkeymyverystrongsecretkey";
    public JwtService() {
        try {
        KeyGenerator keyGen = KeyGenerator.getInstance("HmacSHA256");
        SecretKey sk = keyGen.generateKey();
        OurSecretKey = Base64.getEncoder().encodeToString(sk.getEncoded());
        }catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public String genrateToken(String Username) {

        Map<String,Object> claims = new HashMap<>();
        return Jwts
                .builder()
                .addClaims(claims)
                .setSubject(Username)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 4))  // 4 min
                .signWith(getKey())
                .compact();
    }
    private Key getKey(){
        byte[] keybyte = Decoders.BASE64.decode(OurSecretKey);
        return Keys.hmacShaKeyFor(keybyte);
    }

    public String getUsernameByJwtToken(String token) {

        return extractClaim(token, Claims::getSubject);
    }

    private <T> T extractClaim(String token, Function<Claims,T> claimResolver) {
        final Claims claims = extractAllClaims(token);
        return claimResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts
                .parserBuilder()
                .setSigningKey(getKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public boolean validateToken(String token, UserDetails userDetails) {
        String Username = getUsernameByJwtToken(token);
        return Username.equals(userDetails.getUsername()) && !IsTokenExpired(token) ;
    }

    private boolean IsTokenExpired( String token) {
        return extractTokenExpiration(token).before(new Date());
    }

    private Date extractTokenExpiration(String token) {
        return extractClaim(token,Claims::getExpiration);
    }
}
