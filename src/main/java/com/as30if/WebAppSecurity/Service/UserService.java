package com.as30if.WebAppSecurity.Service;

import com.as30if.WebAppSecurity.entity.User;
import com.as30if.WebAppSecurity.reposiroty.UserEntryRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
@Slf4j
public class UserService {

    @Autowired
    private UserEntryRepository userEntryRepository;

    private static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public List<User> getAllUser(){
        return userEntryRepository.findAll();
    }

    public void saveEntry(User userData){
        userEntryRepository.save(userData);
    }

    public boolean saveNewUser(User user){
        try {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setRoles(Arrays.asList("USER"));
            userEntryRepository.save(user);
            log.info("Entry created");
            return true;

        } catch (Exception e) {
            return false;        }

    }

    public User findByUserName(String userName){
        return userEntryRepository.findByUserName(userName);
    }

    public void saveAdmin(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(Arrays.asList("ADMIN"));
        userEntryRepository.save(user);
    }
}
