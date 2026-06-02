package com.cg.cgbank.data;

import com.cg.cgbank.entity.Department;
import com.cg.cgbank.entity.Employee;
import com.cg.cgbank.model.Product;
import com.cg.cgbank.model.Student;
import org.reactivestreams.Publisher;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class ProductData {


    public List<Department> getDepartments() {
        return Arrays.asList(
                new Department(1, "IT"),
                new Department(2, "HR"),
                new Department(3, "Finance")
        );
    }

//    List<Department> departments =
  public List<Employee> getEmployees() {
      return Arrays.asList(
              new Employee(1, "Amit", 60000, getDepartments().get(1)),
              new Employee(2, "Rahul", 70000, getDepartments().get(2)),
              new Employee(3, "Neha", 80000, getDepartments().get(1)),
              new Employee(4, "Priya", 50000, getDepartments().get(3)),
              new Employee(5, "Suresh", 90000, getDepartments().get(1))
      );
  }

    public List<Employee> getEmployeesByDeptId() {
        return Arrays.asList(
                new Employee(1, "Amit", 60000, 1),
                new Employee(2, "Rahul", 70000, 2),
                new Employee(3, "Neha", 80000, 1),
                new Employee(4, "Priya", 50000, 3),
                new Employee(5, "Suresh", 90000, 1)
        );
    }
   // List<Employee> employees =

    public List<Product> listOfProducts() {
      return   List.of(
                new Product("1","A",10.0),
                new Product("101","A",10.0),
                new Product("2","B",20.0),
                new Product("3","C",30.0),
                new Product("4","D",40.0),
                new Product("5","E",50.0),
                new Product("6","F",60.0),
                new Product("7","G",70.0),
                new Product("8","H",80.0),
                new Product("9","I",90.0),
                new Product("10","J",100.0)
        );
    }

    public List<Student> getListOfStudent() {
     return    List.of(
                new Student("Suresh",1,"IT", 56.0),
                new Student("Ramesh",2,"CS", 60.0),
                new Student("Dinesh",3,"Math", 55.0),
                new Student("Gyanesh",4,"Graph", 45.0),
                new Student("Hari",5,"SQL", 50.0),
                new Student("Govind",6,"Vishual Basic", 60.0),
                new Student("Pravin",7,"Internet Protocol", 60.0),
                new Student("Mohan",8,"Swing", 80.0),
                new Student("Manju",9,"ERP", 90.0),
                new Student("Madhav",10,"CRM", 100.0)

        );
    }
}
