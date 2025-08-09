package com.as30if.WebAppSecurity.service;

import com.as30if.WebAppSecurity.Service.UserDetailServiceImpl;
import com.as30if.WebAppSecurity.entity.User;
import com.as30if.WebAppSecurity.reposiroty.UserEntryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.test.context.ActiveProfiles;

import java.util.ArrayList;

import static org.mockito.Mockito.*;

//@ActiveProfiles("dev")
public class UserDetailServiceImplTest {

    @InjectMocks
    private UserDetailServiceImpl userDetailService;

//    @MockBean
    @Mock
    private UserEntryRepository userEntryRepository;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.initMocks(this);
    }

    @Test
    @Disabled
    void loadUserByUserNameTest(){
        //instead of any string you can pass a string, so if particualr name is called then only use mock
        when(userEntryRepository.findByUserName(ArgumentMatchers.anyString())).thenReturn(User.builder().userName("Atif").password("123").roles(new ArrayList<>()).build());
        UserDetails user = userDetailService.loadUserByUsername("Asif");
    }
}
