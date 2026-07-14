package com.example.springboot2;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.xml.crypto.Data;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@Service
public class JWTService {
    Map<String, Objects> data=new HashMap<>();
    private static final String secretkey="njvbjmzkqiunhoumgtrhhyjkmmnvusdhnfuvhjtnietoohnvihvterivffgvfh";


    public String gettokens(String name){
          return Jwts.builder()
                .claims()
                .add(data)
                  .subject(name)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 30))
                .and()
                .signWith(getkey())
                .compact();
    }
    private Key getkey(){
       byte[] bytes =Decoders.BASE64.decode(secretkey);
        return Keys.hmacShaKeyFor(bytes);
    }
}
