package com.saurav.crudproject.service;

import com.saurav.crudproject.dto.EmployeeRequest;
import com.saurav.crudproject.entity.Employee;

import java.util.List;

public interface EmployeeService {
    Employee create(EmployeeRequest req);
    Employee update(Integer id, EmployeeRequest req);
    Employee getById(Integer id);
    void delete(Integer id);
    List<Employee> getAll();
}
