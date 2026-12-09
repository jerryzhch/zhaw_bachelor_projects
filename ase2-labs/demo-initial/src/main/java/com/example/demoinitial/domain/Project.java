package com.example.demoinitial.domain;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Inheritance(strategy= InheritanceType.SINGLE_TABLE)
@DiscriminatorValue(value= "Project")
@DiscriminatorColumn(name= "type", discriminatorType= DiscriminatorType.STRING)
public abstract class Project extends BaseEntity {
    private String name;
    @Column(name= "type", insertable= false, updatable= false)
    protected String type;

    @ManyToMany
    private Set<Employee> employees= new HashSet<Employee>();

    public Project(String name) {
        super();
    }

    public Project() {

    }

    public Set<Employee> getEmployees() {
        return employees;
    }
}