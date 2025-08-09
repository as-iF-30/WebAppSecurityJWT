package com.as30if.WebAppSecurity.Service;

import com.as30if.WebAppSecurity.api.response.WeatherResponse;
import com.as30if.WebAppSecurity.cache.AppCache;
import com.as30if.WebAppSecurity.constant.PlaceHolders;
import com.as30if.WebAppSecurity.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class WeatherService {


     @Value("${weather.api.key}")
     private  String apiKey;
     private  String api;

     @Autowired
     private RestTemplate restTemplate;

     @Autowired
     private AppCache appCache;

     @Autowired
     private RedisService redisService;

     public WeatherResponse getWeather(String city){
          WeatherResponse weatherResponse = redisService.get("weather_of_"+city, WeatherResponse.class);
          if(weatherResponse != null){
               return weatherResponse;
          } else {
               String finalApi =  appCache.appCache.get(AppCache.keys.WEATHER_API.toString()) .replace(PlaceHolders.CITY,city).replace(PlaceHolders.API_KEY,apiKey);
               ResponseEntity<WeatherResponse> response = restTemplate.exchange(finalApi, HttpMethod.GET, null, WeatherResponse.class);
               response.getStatusCode();
               WeatherResponse body = response.getBody();
               if(body != null){
                    redisService.set("weather_of_"+city,body,3000l);
               }
               return body;
          }

     }

     public WeatherResponse PostWeather(String city){
          String finalApi =  api.replace("CITY",city).replace("API_KEY",apiKey);
          HttpHeaders httpHeaders = new HttpHeaders();
          httpHeaders.set("key","value");
          String requestBody = "{\n" +
                  "    \"userName\" : \"Arif\",\n" +
                  "    \"password\" : \"123\"\n" +
                  "}";
          User user = User.builder().userName("Arif").password("123").build();
          HttpEntity<User> httpUser = new HttpEntity<>(user, httpHeaders);
          HttpEntity<String> httpEntity = new HttpEntity<>(requestBody);
          ResponseEntity<WeatherResponse> response = restTemplate.exchange(finalApi, HttpMethod.POST, httpEntity, WeatherResponse.class);
          response.getStatusCode();
          WeatherResponse body = response.getBody();
          return body;
     }
}
