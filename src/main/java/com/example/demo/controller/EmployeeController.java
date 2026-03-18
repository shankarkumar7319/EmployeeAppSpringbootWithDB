package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;

@Controller
public class EmployeeController {

	
	@Autowired
	EmployeeService empservice;
	
	@GetMapping("/")
	public String welcome() {
		return "index";
	}
	
	@PostMapping("/employee")
	@ResponseBody
	public Employee createEmployee(@RequestParam int empId, @RequestParam String empName, 
							       @RequestParam String dep, @RequestParam String title, 
							       @RequestParam String gender, @RequestParam String address,
							       @RequestParam String dob, @RequestParam int salary) 
	{
		Employee emp2 = empservice.getEmployee(empId, empName, dep, title, gender, address, dob, salary);
		return emp2;
	}
	
}
