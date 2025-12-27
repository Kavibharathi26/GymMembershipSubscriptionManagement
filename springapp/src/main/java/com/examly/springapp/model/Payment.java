package com.examly.springapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Payment {
    @Id
    private Long paymentId;

    @Column(name="amount")
    private Double amount;

    @Column(name="date")
    private Double date;

}
