package com.vikao.model;
import jakarta.persistence.*;
@Entity public class Meeting{
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
public Long familyId;public String title,date,place,minutes;
public Long getId(){return id;}public void setId(Long v){id=v;}
public Long getFamilyId(){return familyId;}public void setFamilyId(Long v){familyId=v;}
public String getTitle(){return title;}public void setTitle(String v){title=v;}
public String getDate(){return date;}public void setDate(String v){date=v;}
public String getPlace(){return place;}public void setPlace(String v){place=v;}
public String getMinutes(){return minutes;}public void setMinutes(String v){minutes=v;}}
