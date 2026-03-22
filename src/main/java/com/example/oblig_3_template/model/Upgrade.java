package com.example.oblig_3_template.model;

import jakarta.persistence.*;

@Entity
@Table(name = "upgrade")
public class Upgrade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "name")
    private String name;

    @Column(name = "cost")
    private int cost;

    @Column(name = "title")
    private String title;

    @Column(name = "cpsmulti")
    private double cpsMulti;

    @Column(name = "clickmulti")
    private double clickMulti;

    public Upgrade(){}

    public Upgrade( String name, int cost, String title, double cpsMulti, double clickMulti) {
        this.name = name;
        this.cost = cost;
        this.title = title;
        this.cpsMulti = cpsMulti;
        this.clickMulti = clickMulti;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCost() {
        return cost;
    }

    public void setCost(int cost) {
        this.cost = cost;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getCpsMulti() {
        return cpsMulti;
    }

    public void setCpsMulti(double cpsMulti) {
        this.cpsMulti = cpsMulti;
    }

    public double getClickMulti() {
        return clickMulti;
    }

    public void setClickMulti(double clickMulti) {
        this.clickMulti = clickMulti;
    }
}
