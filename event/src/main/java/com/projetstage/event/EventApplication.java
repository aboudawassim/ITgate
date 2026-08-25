package com.projetstage.event;

import com.projetstage.event.Services.StorageService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.annotation.Resource;

@SpringBootApplication
public class EventApplication implements CommandLineRunner {
    @Resource
    private StorageService storageService ;

    public static void main(String[] args) {
        SpringApplication.run(EventApplication.class, args);
    }

    public void run (String... args) throws Exception {
       // storageService.init() ;

    }
}
