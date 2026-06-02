package com.cg.cgbank.dto;

public class EmployeeDTO {

    private String empName;
    private String deptName;
    private double empSalary;

    public EmployeeDTO(String empName, String deptName, double empSalary) {
        this.empName = empName;
        this.deptName = deptName;
        this.empSalary = empSalary;
    }

    public String getEmpName( ) {
        return empName;
    }

    public String getDeptName( ) {
        return deptName;
    }

    public double getEmpSalary( ) {
        return empSalary;
    }

    @Override
    public String toString( ) {
        return "EmployeeDTO{" +
                "empName='" + empName + '\'' +
                ", deptName='" + deptName + '\'' +
                ", empSalary='" + empSalary + '\'' +
                '}';
    }
}
