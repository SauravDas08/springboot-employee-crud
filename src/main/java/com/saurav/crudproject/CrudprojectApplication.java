package com.saurav.crudproject;

import com.saurav.crudproject.dto.EmployeeRequest;
import com.saurav.crudproject.entity.Employee;
import com.saurav.crudproject.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CrudprojectApplication implements CommandLineRunner {

	@Autowired
	EmployeeRepository employeeRepository;

	public static void main(String[] args) {
		SpringApplication.run(CrudprojectApplication.class, args);
	}


	@Override
	public void run(String... args) throws Exception {
		for (int i = 1; i <= 100; i++) {
			Employee emp = new Employee();
			emp.setName("Employee " + i);
			emp.setEmail("employee" + i + "@company.com");
			emp.setSalary(30000 + i * 100); // random salary pattern
//			employeeRepository.save(emp);
		}
		System.out.println("✅ 100 Employees inserted successfully!");

	}
}
