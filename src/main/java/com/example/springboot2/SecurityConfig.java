package com.example.springboot2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig
{
    @Autowired
    UserDetailsService userDetailsService;
    @Bean
    //removing csrf and login page
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) {
        //remove csrf
         return httpSecurity.csrf(Customizer -> Customizer.disable())
                 .authorizeHttpRequests(a -> a
                         //no authnetication
                         .requestMatchers("/login","/registation").permitAll()
                         .anyRequest().authenticated())
               // .formLogin(Customizer.withDefaults())
               // .httpBasic(Customizer.withDefaults())
                 .build();

        /*// create a login page
       httpSecurity.authorizeHttpRequests(a->a.anyRequest().authenticated());
        // create default password for brower
        httpSecurity.formLogin(Customizer.withDefaults());
        //create for login for postman
        httpSecurity.httpBasic(Customizer.withDefaults());
        return httpSecurity.build();*/

    }
    //create password and username by user
    @Bean
    public UserDetailsService userDetailsService() throws Exception{
        UserDetails u1= User
                .withDefaultPasswordEncoder()
                .username("appu")
                .password("appu@123")
                .roles("admin")
                .build();
       UserDetails u2=User
               .withDefaultPasswordEncoder()
                  .username("puni")
                 .password("puni@123")
                .roles("user")
                 .build();
       return  new InMemoryUserDetailsManager(u1,u2);
    }
    //to interact with database
    @Bean
    public AuthenticationProvider authenticationProvider(){


        DaoAuthenticationProvider d=new DaoAuthenticationProvider(userDetailsService);
        //d.setPasswordEncoder(NoOpPasswordEncoder.getInstance());//
//d.setUserDetailsService(userDetailsService);
        //decrypt the password
        d.setPasswordEncoder(new BCryptPasswordEncoder(10));

        return d;
    }
    //JWWT security
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration){
        return authenticationConfiguration.getAuthenticationManager();
    }
}


