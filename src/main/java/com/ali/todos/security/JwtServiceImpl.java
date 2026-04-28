package com.ali.todos.security;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;
import java.util.Map;
import java.util.function.Function;

@Service
public class JwtServiceImpl implements JwtService{
    @Value("${spring.jwt.secret}")
    private String SECRET_KEY;
    @Value("${spring.jwt.expiration-ms}")
    private long JWT_EXPIRATION;

    @Override
    public String generateToken(Map<String, Object> extraClaims, UserDetails userDetails) {
        return Jwts.builder()
                .setClaims(extraClaims) //like roles and permissions or any other information we want to include in the token
                .setSubject(userDetails.getUsername())//the owner of the token
                .setIssuedAt(new Date((System.currentTimeMillis())))//the time when the token was issued
                .setExpiration(new Date(System.currentTimeMillis() + JWT_EXPIRATION))
                .signWith(getSigningKey(), Jwts.SIG.HS256)//this is the algorithm we will use to sign the token and the key we will use to sign it
                .compact();//this will generate the token and return it as a string
    }

    private SecretKey getSigningKey() {
byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
return Keys.hmacShaKeyFor(keyBytes);
    }

    @Override
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    private<T> T extractClaim(String token , Function<Claims,T>  claimsResolver)
    {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private Claims extractAllClaims(String token)
    {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();//payload has all the claims we included in the token like the subject and the expiration time
    }





private Date ExtractExpiration(String token)
{
    return extractClaim(token,Claims::getExpiration);
}
private boolean isTokenExpired(String token)
{
    return ExtractExpiration(token).before(new Date());
}

    @Override
    public boolean isTokenValid(String token, UserDetails userDetails) {
   final String username = extractUsername(token);
   return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }
}
