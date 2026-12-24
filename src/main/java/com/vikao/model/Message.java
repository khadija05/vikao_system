package com.vikao.model;
import jakarta.persistence.*;
@Entity public class Message{
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
public Long familyId,memberId;public String text;}
