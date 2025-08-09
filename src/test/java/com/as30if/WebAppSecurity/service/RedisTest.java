package com.as30if.WebAppSecurity.service;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

@SpringBootTest
public class RedisTest {

    @Autowired
    private RedisTemplate redisTemplate;

    @Test
    void addValue(){
        //both - serialization and - deserialization are different
        redisTemplate.opsForValue().set("email", "gamil@gmail.com");
        Object email = redisTemplate.opsForValue().get("email");
        System.out.println(email);
    }
}
