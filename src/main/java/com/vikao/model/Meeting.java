package com.vikao.model;
import jakarta.persistence.*;
@Entity public class Meeting{
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
public String title;public String date;public String place;
public String minutes;public Long familyId;}
