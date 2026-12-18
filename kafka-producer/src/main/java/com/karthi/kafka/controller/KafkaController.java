package com.karthi.kafka.controller;

import com.karthi.kafka.model.Product;
import com.karthi.kafka.service.KafkaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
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


    @PostMapping("/")
    public ResponseEntity<String> addProduct(@RequestBody Product product){
        System.out.println("producer: "+product);
        String response = service.sendData(product);
        return new ResponseEntity<String>(response, HttpStatus.OK);

    }
}
