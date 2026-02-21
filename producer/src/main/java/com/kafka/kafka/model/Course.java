package com.kafka.kafka.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Course {
    private String courseId;
    private String title;
    private String trainer;
    private Double price;
    @Override
    public String toString(){
        return "Course [courseId=" + courseId + ", title=" + title + ", trainer=" + trainer + ", price=" + price + "]";    }
}
