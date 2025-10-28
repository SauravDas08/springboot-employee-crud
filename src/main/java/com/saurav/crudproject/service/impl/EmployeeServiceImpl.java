package com.saurav.crudproject.service.impl;

import com.saurav.crudproject.dto.EmployeeRequest;
import com.saurav.crudproject.entity.Employee;
import com.saurav.crudproject.exception.BadRequestException;
import com.saurav.crudproject.exception.ResourceNotFoundException;
import com.saurav.crudproject.repository.EmployeeRepository;
import com.saurav.crudproject.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository repo;


    @Override
    public Employee create(EmployeeRequest req) {

        repo.findByEmail(req.getEmail()).ifPresent(employee -> {
            throw new BadRequestException("Email already Exists" + req.getEmail());
        });

        Employee e = new Employee();
        e.setName(req.getName());
        e.setEmail(req.getEmail());
        e.setSalary(req.getSalary());
        System.out.println("Incoming Salary: " + req.getSalary());

        return repo.save(e);
    }


    @Override
    public Employee update(Integer id, EmployeeRequest req) {

        Employee byId = repo.findById(id).orElseThrow(()-> new ResourceNotFoundException("This Employe with id not found" + id));

        if ( !byId.getEmail().equals(req.getEmail())){
           repo.findByEmail(req.getEmail()).ifPresent(e-> {
               throw  new BadRequestException("This Email is already present " + req.getEmail());
           });
           byId.setEmail(req.getEmail());
        }

        byId.setName(req.getName());
        byId.setSalary(req.getSalary());

        return repo.save(byId);
    }

    @Override
    public Employee getById(Integer id) {

        return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee not found with this id" + id) );

    }

    @Override
    public void delete(Integer id) {
        Employee existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
        repo.delete(existing);
    }

    @Override
    public List<Employee> getAll() {
        return repo.findAll();
    }
}
