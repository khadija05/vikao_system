package com.vikao.model;
import jakarta.persistence.*;
@Entity public class Message{
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
@Column(length=1000) public String text;
public Long familyId;public Long memberId;}
