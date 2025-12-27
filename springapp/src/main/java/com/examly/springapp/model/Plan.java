package com.examly.springapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Plan {
    @Id
    private Long paymentId;

    @Column(name="planName")
    private String planName;

    @Column(name="price")
    private Double price;

    @Column(name="duration")
    private int duration;
    
}
