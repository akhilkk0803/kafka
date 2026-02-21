package com.kafka.kafka.service;


import com.kafka.kafka.model.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {

    private String message;

    @KafkaListener(topics="kafka-learn-topic",groupId = "group-1")
    public void consumer(Course course){
        message = course + "Got data from kafka";
        System.out.println(message);
    }
    public String getMessage(){
        return message;
    }

}
