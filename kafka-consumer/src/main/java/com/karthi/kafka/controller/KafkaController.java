package com.karthi.kafka.controller;

import com.karthi.kafka.service.KafkaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/kafka")
public class KafkaController {

    @Autowired
    private final KafkaService service;

    public KafkaController(KafkaService service) {
        this.service = service;
    }


    @GetMapping("/")
    public ResponseEntity<String> getProduct(){
        String response = service.getMessage();
        System.out.println(response);
        return new ResponseEntity<String>(response, HttpStatus.OK);

    }
}
