package com.vikao.model;
import jakarta.persistence.*;
@Entity public class Message{
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
public Long familyId;@Column(length=2000) public String text;
public Long getId(){return id;}public void setId(Long v){id=v;}
public Long getFamilyId(){return familyId;}public void setFamilyId(Long v){familyId=v;}
public String getText(){return text;}public void setText(String v){text=v;}}
