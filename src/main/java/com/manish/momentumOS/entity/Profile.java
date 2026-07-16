package com.manish.momentumOS.entity;

import jakarta.persistence.*;

@Entity
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id ;

    //owning side because used the @JoinColumn here 
    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;
}
