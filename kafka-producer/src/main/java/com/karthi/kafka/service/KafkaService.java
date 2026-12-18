package com.karthi.kafka.service;

import com.karthi.kafka.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {

    @Autowired
    private KafkaTemplate<String, Product> kafkaTemplate;

    public String sendData(Product product){
        kafkaTemplate.send("products","baseProduct",product);
        return "Product data sent successfully.";
    }

}