package com.example.springboot2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
//@RequestMapping("/users")
public class UserController {
    @Autowired
    UserService userService;
    @Autowired
    AuthenticationManager manager;
    @Autowired
    JWTService jwtService;


    @PostMapping("/insert")
    public Users insertdata(@RequestBody Users u){

        return userService.insertdata(u);
    }
    //login authentication
    @PostMapping("/login")
    public String login(@RequestBody Users u){
        //to authenticate password and user for first time
        Authentication a=manager.authenticate(new UsernamePasswordAuthenticationToken(u.getName(),u.getPassword()));
        //to check if authenticate is done or not
        if(a.isAuthenticated()) {
            //to generate the tokens
            return jwtService.gettokens(u.getName());
            //return "login successfully";
        }
        else{
            return " login to failed";
        }
    }







   @GetMapping("/fetch")
    public List<Users> fetch(){
        return userService.fetch();
   }
}
