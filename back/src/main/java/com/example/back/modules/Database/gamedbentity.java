package com.example.back.modules.Database;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class gamedbentity{

  @Id  
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;
  String name;

  public Long getId(){
    return id;
  }

  public String getName(){
    return name;
  }
  public void setName(String name){
    this.name=name;
  }

  }
