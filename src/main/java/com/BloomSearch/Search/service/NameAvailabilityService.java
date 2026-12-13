package com.BloomSearch.Search.service;

import com.BloomSearch.Search.entity.RegisteredName;
import com.BloomSearch.Search.repository.RegisteredNameRepo;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import redis.clients.jedis.UnifiedJedis;


@Slf4j
@Service
public class NameAvailabilityService {



    private static final String KEY = "bloom:names";

    @Autowired
    private RegisteredNameRepo repo;

    @Autowired
    private UnifiedJedis jedis;

    @PostConstruct
    public void syncFromDb() {
        for (RegisteredName item : repo.findAll()) {
            jedis.bfAdd(KEY, item.getUsername().trim().toLowerCase());
        }
    }



    public boolean name_available(String rawName) { // this checks weather name is available or now..
//         core part that does bloom search using jedis bfExists
        String name = rawName.trim().toLowerCase();
        log.info("bfExists method on redis to determine name availability");
        if (!jedis.bfExists(KEY, name)) {
            log.info("redis detected " + name + "  is definitely available");

            return true; // Definitely available
        }
        else {
            log.info("checking name in H2 db. for confirming false positive");
            boolean flag = repo.existsByUsername(name); // for false positive, confirm from H2

            if(flag){
                log.info( name + " was found in H2 database.");
            }
            else {
                log.info(name + " was not found in H2 database");
            }

            return !flag;
        }

    }

    public boolean registerName(String rawName) {
        String name = rawName.trim().toLowerCase();
        log.info("passing name to name_availability function");
        if (!name_available(name)) return false;


log.info(name + " saved added in H2 db");
        repo.save(new RegisteredName(name)); //save the name after confirming that name is available
        log.info(name + " saved added in redis db for future bloom search");
        jedis.bfAdd(KEY, name); // add this to jedis bloom search

        return true;
    }
}