package com.cg.cgbank.service;

import com.cg.cgbank.data.ProductData;
import com.cg.cgbank.dto.EmployeeDTO;
import com.cg.cgbank.entity.Department;
import com.cg.cgbank.entity.Employee;
import com.cg.cgbank.repository.DepartmentRepository;
import com.cg.cgbank.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
/*import java.util.Optional;*/
import java.util.stream.Collectors;

@Service
public class EmployeeServices {

    @Autowired
    private ProductData productData;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    public List<EmployeeDTO> getEmployeesDTO() {
    //  return   productData.getEmployeesByDeptId()
      return   productData.getEmployees()
                .stream()
                .map(emp -> new EmployeeDTO(
                        emp.getEmpName(),
                        emp.getDepartment().getName(),
                        emp.getSalary()
                ))
                .collect(Collectors.toList());

    }



    public Employee saveEmployee(Employee employee) {

        if (employee.getDepartment() == null || employee.getDepartment().getName() == null) {
            throw new IllegalArgumentException("Department name must not be null");
        }

        String deptName = employee.getDepartment().getName();

       Department department = departmentRepository.findByName(deptName)
                .orElseGet(() -> {
                    Department newDept = new Department();
                    newDept.setName(deptName);
                    return departmentRepository.save(newDept);
                });

        return employeeRepository.save(employee);
    }


    public Employee getEmployeeById(Integer empId) {
        return employeeRepository.findById(empId).orElse(null);
    }

    public void deleteEmployee(Integer empId) {
        employeeRepository.deleteById(empId);
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }
}
