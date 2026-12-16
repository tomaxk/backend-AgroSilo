package com.example.BackendSilos.model;

import jakarta.persistence.*;

@Entity
@Table(name = "farms")
public class Farm {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String location;
    private String owner;
    private int totalSilos;

    public Farm() {}

    public Farm(String name, String location, String owner, int totalSilos) {
        this.name = name;
        this.totalSilos = totalSilos;
        this.owner = owner;
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public int getTotalSilos() {
        return totalSilos;
    }

    public void setTotalSilos(int totalSilos) {
        this.totalSilos = totalSilos;
    }
}

