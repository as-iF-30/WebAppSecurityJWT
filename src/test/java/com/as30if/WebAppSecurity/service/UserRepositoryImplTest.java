package com.as30if.WebAppSecurity.service;

import com.as30if.WebAppSecurity.Service.UserRepositoryImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class UserRepositoryImplTest {

    @Autowired
    UserRepositoryImpl userRepository;

    @Test
    public void testing(){
        Assertions.assertNotNull(userRepository.getUserForSA());
    }
}
