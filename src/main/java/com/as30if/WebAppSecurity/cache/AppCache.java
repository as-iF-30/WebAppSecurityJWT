package com.as30if.WebAppSecurity.cache;

import com.as30if.WebAppSecurity.entity.ConfigJournalAppEntity;
import com.as30if.WebAppSecurity.reposiroty.ConfigJournalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class AppCache {

    public enum keys{
        WEATHER_API
    }

    @Autowired
    ConfigJournalRepository configJournalRepository;

    public Map<String, String> appCache;

    @PostConstruct
    public void init(){
        appCache = new HashMap<>();
        List<ConfigJournalAppEntity> apis = configJournalRepository.findAll();
        for(ConfigJournalAppEntity configJournalAppEntity : apis){
            appCache.put(configJournalAppEntity.getKey(),configJournalAppEntity.getValue());
        }
    }
}
