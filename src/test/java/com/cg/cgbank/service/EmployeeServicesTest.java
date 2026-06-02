/*
package com.cg.cgbank.service;

import com.cg.cgbank.data.ProductData;
import com.cg.cgbank.dto.EmployeeDTO;
import com.cg.cgbank.entity.Department;
import com.cg.cgbank.entity.Employee;
import com.cg.cgbank.repository.DepartmentRepository;
import com.cg.cgbank.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static reactor.core.publisher.Mono.when;

class EmployeeServicesTest {


    @Mock
    private ProductData productData;

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private DepartmentRepository departmentRepository;

    @InjectMocks
    private EmployeeServices employeeServices;


    private Employee employee;
    private Department department;


  */
/*  public EmployeeServicesTest() {
        MockitoAnnotations.openMocks(this);
    }*//*



    @BeforeEach
    void setup() {
        department = new Department();
        department.setName("IT");

        employee = new Employee();
        employee.setEmpName("Amit");
        employee.setSalary(60000);
        employee.setDepartment(department);
    }

 */
/*   @Test
    void testGetEmployeesDTO() {
        when()
    }*//*


   */
/* @Test
    public void testGetEmployeesDTO()() {

        Department dept = new Department();
        dept.setName("IT");

        Employee emp = new Employee();
        emp.setEmpName("Ram");
        emp.setSalary(50000);
        emp.setDepartment(dept);



        List<EmployeeDTO> results = employeeServices.getEmployeesDTO();

        assertEquals(1, results.size());

    }*//*

}*/
