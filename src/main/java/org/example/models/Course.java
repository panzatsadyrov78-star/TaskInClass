package org.example.models;

import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Course {
    private Long id;
    private String title;
    private int duration;
    private int price;

    public Course(String title, int duration, int price) {
        this.title = title;
        this.duration = duration;
        this.price = price;
    }
}
