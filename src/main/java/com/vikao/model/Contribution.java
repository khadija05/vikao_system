package com.vikao.model;
import jakarta.persistence.*;
@Entity
public class Contribution{
@Id @GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;
private Long familyId;
private Long memberId;
private String name;
private String month;
private Long amount;
private Long paid;
public Long getId(){return id;}
public void setId(Long id){this.id=id;}
public Long getFamilyId(){return familyId;}
public void setFamilyId(Long familyId){this.familyId=familyId;}
public Long getMemberId(){return memberId;}
public void setMemberId(Long memberId){this.memberId=memberId;}
public String getName(){return name;}
public void setName(String name){this.name=name;}
public String getMonth(){return month;}
public void setMonth(String month){this.month=month;}
public Long getAmount(){return amount;}
public void setAmount(Long amount){this.amount=amount;}
public Long getPaid(){return paid;}
public void setPaid(Long paid){this.paid=paid;}
}
