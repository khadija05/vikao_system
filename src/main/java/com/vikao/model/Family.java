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
private String country;
private String language;
private LocalDate paidUntil;
private Boolean suspended;
public Long getId(){return id;}
public void setId(Long id){this.id=id;}
public String getName(){return name;}
public void setName(String name){this.name=name;}
public String getType(){return type;}
public void setType(String type){this.type=type;}
public Integer getPeople(){return people;}
public void setPeople(Integer people){this.people=people;}
public String getCountry(){return country;}
public void setCountry(String country){this.country=country;}
public String getLanguage(){return language;}
public void setLanguage(String language){this.language=language;}
public LocalDate getPaidUntil(){return paidUntil;}
public void setPaidUntil(LocalDate paidUntil){this.paidUntil=paidUntil;}
public Boolean getSuspended(){return suspended;}
public void setSuspended(Boolean suspended){this.suspended=suspended;}
}
