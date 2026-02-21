package com.kafka.kafka.service;


import com.kafka.kafka.model.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {

    @Autowired
    private KafkaTemplate<String , Course> kafkaTemplate;

    public String sendMessage(Course course){
        kafkaTemplate.send("kafka-learn-topic","course",course);
        return "Course messag sent to kafka server";
    }
}
