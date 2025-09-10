package com.example.sitemesh.model;


import javax.persistence.*;


@Entity
@Table(name = "users")
public class User {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


@Column(unique = true)
private String username;
private String fullname;
private String phone;
private String imagePath;


// getters & setters
}