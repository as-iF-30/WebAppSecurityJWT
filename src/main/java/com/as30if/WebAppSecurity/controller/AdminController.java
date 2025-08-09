package com.as30if.WebAppSecurity.controller;

import com.as30if.WebAppSecurity.Service.UserService;
import com.as30if.WebAppSecurity.cache.AppCache;
import com.as30if.WebAppSecurity.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private AppCache appCache;

    @GetMapping("all-user")
    public ResponseEntity<List<User>> getAllUser() {
        List<User> allUser = userService.getAllUser();
        if (allUser != null && !allUser.isEmpty()) {
            return new ResponseEntity<>(allUser, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("new-admin")
    public void createAdmin(@RequestBody User user){
        userService.saveAdmin(user);

    }

    @GetMapping("clear-cache")
    public void clearCache(){
        appCache.init();
    }

}
