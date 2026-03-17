package com.asset.model;
import jakarta.persistence.*;

@Entity
public class Asset {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
private String name;
private String type;
private boolean deleted=false;

public Long getId(){return id;}
public String getName(){return name;}
public void setName(String name){this.name=name;}
public String getType(){return type;}
public void setType(String type){this.type=type;}
public boolean isDeleted(){return deleted;}
public void setDeleted(boolean deleted){this.deleted=deleted;}
}
