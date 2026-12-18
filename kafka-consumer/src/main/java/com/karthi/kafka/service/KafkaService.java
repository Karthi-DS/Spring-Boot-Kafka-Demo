package com.karthi.kafka.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.karthi.kafka.model.Product;

import lombok.Getter;

@Service
public class KafkaService {

    @Getter
    private String message;


    @KafkaListener(topics = "products", groupId="receiver1")
    public String getData(Product product){
        message = product + "got the product";
        System.out.println(message);
        return "Product data received successfully.";
    }


}