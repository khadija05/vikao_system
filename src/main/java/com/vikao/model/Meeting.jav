package com.vikao.model;
import jakarta.persistence.*;
@Entity public class Meeting{
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
public String titlye,date,place,minutes;public Long familyId;}
