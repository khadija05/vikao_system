package com.vikao.model;
import jakarta.persistence.*;
@Entity public class Contribution{
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
public Long memberId,familyId;public int amount,paid;public String month;}
