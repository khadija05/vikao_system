package com.vikao.model;
import jakarta.persistence.*;import java.time.LocalDate;
@Entity public class Payment{
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
public Long familyId;public String familyName;public int members,amount;
public LocalDate date=LocalDate.now();}
