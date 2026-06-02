package com.cg.cgbank.entity;

import jakarta.persistence.*;
import lombok.NoArgsConstructor;

@Entity
@Table(name="department")
/*@NoArgsConstructor*/
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name= "cg_dept_name",unique = true)
    private String name;

    public Department( ) {
    }

    public Department(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId( ) {
        return id;
    }

    public String getName( ) {
        return name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString( ) {
        return "Department{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
