package com.cg.cgbank.contoller;

import com.cg.cgbank.dto.EmployeeDTO;
import com.cg.cgbank.entity.Employee;
import com.cg.cgbank.service.EmployeeServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    @Autowired
    private EmployeeServices employeeServices;

    @GetMapping("/all")
    public ResponseEntity<List<Employee>>  getAllEmployee() {
        List<Employee> allEmployees = employeeServices.getAllEmployees();
        return new ResponseEntity<>(allEmployees, HttpStatus.OK);
    }
    @GetMapping("/name-dept-salary")
    public ResponseEntity<List<EmployeeDTO>> getEmployeeNameDeptSalary() {
        List<EmployeeDTO> employeesDTO = employeeServices.getEmployeesDTO();

        return new ResponseEntity<>(employeesDTO, HttpStatus.OK);
    }



    @PostMapping("/save")
    public ResponseEntity<Employee> saveEmployee(@RequestBody Employee emp) {
        Employee savedEmp = employeeServices.saveEmployee(emp);
        return new ResponseEntity<>(savedEmp, HttpStatus.CREATED);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Integer id) {
        Employee emp = employeeServices.getEmployeeById(id);
        return new ResponseEntity<>(emp, HttpStatus.OK);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Integer id) {
        employeeServices.deleteEmployee(id);
        return new ResponseEntity<>("Employee deleted successfully", HttpStatus.OK);
    }

}
