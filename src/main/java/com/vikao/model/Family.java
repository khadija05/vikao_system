package com.vikao.model;
import jakarta.persistence.*;
import java.time.LocalDate;
@Entity
public class Family{
@Id @GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;
private String name;
private String type;
private Integer people;
private LocalDate paidUntil;
@Column(nullable=false)
private Boolean suspended=false;
public Long getId(){return id;}
public void setId(Long id){this.id=id;}
public String getName(){return name;}
public void setName(String name){this.name=name;}
public String getType(){return type;}
public void setType(String type){this.type=type;}
public Integer getPeople(){return people;}
public void setPeople(Integer people){this.people=people;}
public LocalDate getPaidUntil(){return paidUntil;}
public void setPaidUntil(LocalDate paidUntil){this.paidUntil=paidUntil;}
public Boolean getSuspended(){return suspended;}
public void setSuspended(Boolean suspended){this.suspended=suspended;}
}
