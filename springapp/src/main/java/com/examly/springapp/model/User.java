package com.examly.springapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class User {
    @Id
    private Long userId;

    @Column(name="userName")
    private String userName;

    @Column(name="email")
    private String email;

    @Column(name="phone")
    private String phone;
    
}
