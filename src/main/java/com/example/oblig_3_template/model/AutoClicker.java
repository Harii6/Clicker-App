package com.example.oblig_3_template.model;

import jakarta.persistence.*;

@Entity
@Table(name = "autoclicker")
public class AutoClicker {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "name")
    private String name;

    @Column(name = "cost")
    private int cost;

    @Column(name = "cps")
    private int cps;

    @Column(name = "title")
    private String title;

    public AutoClicker(){}

    public AutoClicker( String name, int cost, int cps, String title) {
        this.name = name;
        this.cost = cost;
        this.cps = cps;
        this.title = title;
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

    public int getCps() {
        return cps;
    }

    public void setCps(int cps) {
        this.cps = cps;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

