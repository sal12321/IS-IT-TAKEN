package com.BloomSearch.Search.controller;

import com.BloomSearch.Search.service.NameAvailabilityService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;


@Slf4j
@RestController
@CrossOrigin(origins = "http://localhost:3000")

@RequestMapping("/api/names")

public class NameAvailabilityController {
    @Autowired
    private NameAvailabilityService service;


    @GetMapping("/check")
    public boolean check(@RequestParam String name){

        log.info("request received at /check");

        return service.name_available(name);



    }

    @PostMapping("/check")
    public ResponseEntity<?> register(@RequestParam String name){
        log.info(name + " received as params in post mapping /check");
        if(name == null || name.trim().isEmpty()){
            return ResponseEntity.badRequest().body(Map.of("error", "username cannot be empty"));
        }

        boolean created =  service.registerName(name);
        if(!created){
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error" ,  name + " is already taken"));
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("name", name.trim().toLowerCase()));
    }

}
