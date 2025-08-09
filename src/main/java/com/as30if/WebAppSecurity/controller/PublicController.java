package com.as30if.WebAppSecurity.controller;

import com.as30if.WebAppSecurity.Service.UserService;
import com.as30if.WebAppSecurity.entity.User;
import com.as30if.WebAppSecurity.utils.JwtUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@Slf4j
@RestController
@RequestMapping("/public")
public class PublicController {

    @Autowired
    private UserService userService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private JwtUtils jwtUtils;


    @PostMapping("login")
    public ResponseEntity<String> login(@RequestBody User userData){
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(userData.getUserName(), userData.getPassword())); //will check with userdetailsserviceimpl
            UserDetails userDetails = userDetailsService.loadUserByUsername(userData.getUserName());
            String jwt = jwtUtils.generateToken(userDetails.getUsername());
            return  new ResponseEntity<>(jwt, HttpStatus.OK);

        } catch (Exception e){
            log.error("Exception occurred while creatingAuthentication");
            return new ResponseEntity<>("Incorrect userName or password", HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("signup")
    public ResponseEntity<?> signup(@RequestBody User userData){
        try{
            userService.saveNewUser(userData);
            return new ResponseEntity<>(userData, HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
}
