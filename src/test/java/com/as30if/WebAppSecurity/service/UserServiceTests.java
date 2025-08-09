package com.as30if.WebAppSecurity.service;

import com.as30if.WebAppSecurity.Service.UserService;
import com.as30if.WebAppSecurity.entity.User;
import com.as30if.WebAppSecurity.reposiroty.UserEntryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Disabled
public class UserServiceTests {

    @Autowired
    private UserEntryRepository userEntryRepository;

    @Autowired
    private UserService userService;

    //@BeforeEach
    //@BeforeAll
    //@AfterAll
    //@AfterEach

    @Disabled
    @Test
    public void testFindByUserName(){
        assertNotNull(userEntryRepository.findByUserName("Atif"));
    }

    @ParameterizedTest
    @CsvSource({
            "1,1,2",
            "2,2,4"
    })
    public void test(int a, int c, int expected){
        assertEquals(expected, a+c);
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "Atif",
            "Arif",
            "xyz"
    })
    public void testFindByUserName(String name){
        assertNotNull(userEntryRepository.findByUserName(name));
    }

//    @ParameterizedTest
//    @EnumSource(  {
//            "Atif",
//            "Arif",
//            "xyz"
//    })
//    public void testFindByUserName(String name){
//        assertNotNull(userEntryRepository.findByUserName(name));
//    }

    @ParameterizedTest
    @ArgumentsSource(UserArgumentProvider.class)
    public void testSaveNewUser(User user){
        assertTrue(userService.saveNewUser(user));
    }

}
