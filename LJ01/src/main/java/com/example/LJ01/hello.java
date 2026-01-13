package com.example.LJ01;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class hello {
    @GetMapping("/")
    public String helllo(){
        return "This Is The First Line By LJ";
    }
}
// LOCAL HOST FOR SPRINGBOOT IS : 8080