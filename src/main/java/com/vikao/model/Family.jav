package com.vikao.model;
import jakarta.persistence.*;import java.time.LocalDate;
@Entity public class Family{
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
public String name g;public String type;public int people;
public LocalDate paidUntil=LocalDate.now().plusDays(14);
public boolean suspended=false;
public boolean isActive(){return !suspended&&paidUntil!=null&&!paidUntil.isBefore(LocalDate.now());}}
