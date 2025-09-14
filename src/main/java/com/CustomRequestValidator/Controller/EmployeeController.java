package com.CustomRequestValidator.Controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.CustomRequestValidator.Entity.Employee;
import com.CustomRequestValidator.Service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

	@Autowired
	private EmployeeService employeeService;

	public EmployeeController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}


	@PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody Employee employee, BindingResult result) {
	
	if (result.hasErrors()) {
	        List<Map<String, String>> errors = result.getFieldErrors().stream()
	            .map(error -> {
	                Map<String, String> map = new HashMap<>();
	                map.put("message", error.getDefaultMessage());
	                return map;
	            })
	            .collect(Collectors.toList());
	        return ResponseEntity.badRequest().body(errors);
	}

    Employee savedEmployee = employeeService.addEmployee(employee);
    return ResponseEntity.ok(savedEmployee);

	}
	
	@GetMapping
	public ResponseEntity<List<Employee>> getAllEmployee(){
		List<Employee> li = employeeService.getAllEmployee();
		return ResponseEntity.ok(li);
	}
	
	

}
