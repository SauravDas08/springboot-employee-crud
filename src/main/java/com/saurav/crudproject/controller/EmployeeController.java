package com.saurav.crudproject.controller;

import com.saurav.crudproject.dto.EmployeeRequest;
import com.saurav.crudproject.entity.Employee;
import com.saurav.crudproject.response.APIResponse;
import com.saurav.crudproject.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<APIResponse<Employee>> create(@Valid @RequestBody EmployeeRequest req) {
        Employee created = employeeService.create(req);
        APIResponse<Employee> resp = APIResponse.<Employee>builder()
                .recordCount(1)
                .response(created)
                .message("Employee created")
                .status(org.springframework.http.HttpStatus.CREATED)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(org.springframework.http.HttpStatus.CREATED).body(resp);
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<APIResponse<List<Employee>>> listAll() {
        List<Employee> all = employeeService.getAll();
        APIResponse<List<Employee>> resp = APIResponse.<List<Employee>>builder()
                .recordCount(all.size())
                .response(all)
                .message("Fetched all employees")
                .status(org.springframework.http.HttpStatus.OK)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.ok(resp);
    }

//    // pageable endpoint: use ?page=0&size=10&sort=salary,desc
//    @GetMapping(value = "/page", produces = MediaType.APPLICATION_JSON_VALUE)
//    public ResponseEntity<APIResponse<Page<Employee>>> page(Pageable pageable) {
//        Page<Employee> page = employeeService.getAll(pageable);
//        APIResponse<Page<Employee>> resp = APIResponse.<Page<Employee>>builder()
//                .recordCount((int) page.getTotalElements())
//                .response(page)
//                .message("Fetched employees page")
//                .status(org.springframework.http.HttpStatus.OK)
//                .timestamp(LocalDateTime.now())
//                .build();
//        return ResponseEntity.ok(resp);
//    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<APIResponse<Employee>> getById(@PathVariable Integer id) {
        Employee e = employeeService.getById(id);
        APIResponse<Employee> resp = APIResponse.<Employee>builder()
                .recordCount(1)
                .response(e)
                .message("Employee fetched")
                .status(org.springframework.http.HttpStatus.OK)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.ok(resp);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<APIResponse<Employee>> update(@PathVariable Integer id, @Valid @RequestBody EmployeeRequest req) {
        Employee u = employeeService.update(id, req);
        APIResponse<Employee> resp = APIResponse.<Employee>builder()
                .recordCount(1)
                .response(u)
                .message("Employee updated")
                .status(org.springframework.http.HttpStatus.OK)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.ok(resp);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<APIResponse<Void>> delete(@PathVariable Integer id) {
        employeeService.delete(id);
        APIResponse<Void> resp = APIResponse.<Void>builder()
                .message("Employee deleted")
                .status(org.springframework.http.HttpStatus.NO_CONTENT)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(org.springframework.http.HttpStatus.NO_CONTENT).body(resp);
    }
}
