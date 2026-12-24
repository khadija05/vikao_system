package com.vikao.model;
import jakarta.persistence.*;import java.time.LocalDate;
@Entity public class Family{
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
public String name;public boolean suspended=false;
public LocalDate paidUntil=LocalDate.now().plusDays(14);
public boolean isActive(){return !suspended&&!LocalDate.now().isAfter(paidUntil);}}
