package com.cg.cgbank.repository;

import com.cg.cgbank.entity.Department;
import org.reactivestreams.Publisher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Integer> {

   Optional<Department> findByName(String deptName);
}
