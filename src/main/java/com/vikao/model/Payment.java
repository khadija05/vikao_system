package com.vikao.model;
import jakarta.persistence.*;import java.time.LocalDate;
@Entity public class Payment{
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
public Long familyId;public String familyName;
public int members;public int amount;
public LocalDate date=LocalDate.now();
public Long getId(){return id;}public void setId(Long v){id=v;}
public Long getFamilyId(){return familyId;}public void setFamilyId(Long v){familyId=v;}
public String getFamilyName(){return familyName;}public void setFamilyName(String v){familyName=v;}
public int getMembers(){return members;}public void setMembers(int v){members=v;}
public int getAmount(){return amount;}public void setAmount(int v){amount=v;}
public LocalDate getDate(){return date;}public void setDate(LocalDate v){date=v;}}
