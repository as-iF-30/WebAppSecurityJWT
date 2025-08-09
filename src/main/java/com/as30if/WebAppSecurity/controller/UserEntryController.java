package com.as30if.WebAppSecurity.controller;

import com.as30if.WebAppSecurity.Service.UserService;
import com.as30if.WebAppSecurity.Service.WeatherService;
import com.as30if.WebAppSecurity.api.response.WeatherResponse;
import com.as30if.WebAppSecurity.entity.User;
import com.as30if.WebAppSecurity.reposiroty.UserEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserEntryController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserEntryRepository userEntryRepository;

    @Autowired
    private WeatherService weatherService;


    @PutMapping()
    public ResponseEntity<?> updateUser(@RequestBody User userData){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        User userInDb = userService.findByUserName(userName);
        userInDb.setUserName(userData.getUserName());
        userInDb.setPassword(!userData.getPassword().equals("") ? userData.getPassword() : userInDb.getPassword());
        userService.saveNewUser(userInDb);
        return new ResponseEntity<>(userInDb,HttpStatus.OK);

    }

    @DeleteMapping()
    public ResponseEntity<?> deleteUserByName(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        userEntryRepository.deleteByUserName(authentication.getName());
        return new ResponseEntity<>(HttpStatus.OK);

    }

    @GetMapping
    public ResponseEntity<?> greetings(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        WeatherResponse weatherResponse = weatherService.getWeather("Mumbai");
        String message = "";
        if(weatherResponse != null){
          message = " Weather feels like " + weatherResponse.getCurrent().getFeelslike();
        }
        return new ResponseEntity<>("Hi "+authentication.getName()+message,HttpStatus.OK);
    }


}
