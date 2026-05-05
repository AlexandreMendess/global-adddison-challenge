package com.addison.global.entities;

import jakarta.persistence.*;

@Entity(name = "user_id")
public class UserId {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_token",  unique = true, nullable = false)
    private String id;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
