package com.cg.cgbank.entity;

import jakarta.persistence.*;


@Entity
@Table(name="employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name="cg_emp_name")
    private String empName;
    @Column(name="cg_emp_salary")
    private double salary;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name="dept_id")
    private Department department;

    public Employee( ) {
    }

    public Employee(int id, String empName, double salary, int deptId) {
        this.id = id;
        this.empName = empName;
        this.salary = salary;
        this.department = new Department(deptId, null);
    }

    public Employee(int id, String empName, double salary, Department department) {
        this.id = id;
        this.empName = empName;
        this.salary = salary;
        this.department =department;
    }

    public int getId( ) {
        return id;
    }

    public String getEmpName( ) {
        return empName;
    }

    public double getSalary( ) {
        return salary;
    }

    public Department getDepartment( ) {
        return department;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    @Override
    public String toString( ) {
        return "Employee{" +
                "id=" + id +
                ", empName='" + empName + '\'' +
                ", salary=" + salary +
                ", department=" + department +
                '}';
    }
}
