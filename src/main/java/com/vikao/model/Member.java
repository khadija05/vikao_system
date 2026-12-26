package com.vikao.model;
import jakarta.persistence.*;
@Entity public class Member{
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
public Long familyId;public String name,phone,password,role;
public Long getId(){return id;}public void setId(Long v){id=v;}
public Long getFamilyId(){return familyId;}public void setFamilyId(Long v){familyId=v;}
public String getName(){return name;}public void setName(String v){name=v;}
public String getPhone(){return phone;}public void setPhone(String v){phone=v;}
public String getPassword(){return password;}public void setPassword(String v){password=v;}
public String getRole(){return role;}public void setRole(String v){role=v;}}
