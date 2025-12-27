package com.examly.springapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Subscription {
    @Id
    private Long subscriptionId;

    @Column(name="userId")
    private Long userId;

    @Column(name="startDate")
    private int startDate;

    @Column(name="endDate")
    private int endDate;

    @Column(name="status")
    private String status;
}
