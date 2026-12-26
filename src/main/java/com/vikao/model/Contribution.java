package com.vikao.model;
import jakarta.persistence.*;
@Entity public class Contribution{
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
public Long familyId,memberId,amount,paid;public String month;
public Long getId(){return id;}public void setId(Long v){id=v;}
public Long getFamilyId(){return familyId;}public void setFamilyId(Long v){familyId=v;}
public Long getMemberId(){return memberId;}public void setMemberId(Long v){memberId=v;}
public Long getAmount(){return amount;}public void setAmount(Long v){amount=v;}
public Long getPaid(){return paid;}public void setPaid(Long v){paid=v;}
public String getMonth(){return month;}public void setMonth(String v){month=v;}}
