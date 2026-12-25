package com.vikao.model;
import jakarta.persistence.*;
@Entity public class Member{
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
public String name;public String phone;public String password;
public String role;public Long familyId;}
