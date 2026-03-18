package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;

@Service
public class EmployeeService {
	
	@Autowired
	EmployeeRepository empRepo;

	public Employee getEmployee(int empId,
								String empName,
								String dep,
								String title,
								String gender,
								String address,
								String dob,
								int salary) 
	{
		Employee emp = new Employee(empId, empName, dep, title, gender, address, dob, salary);
		return empRepo.save(emp);
		
	}
}
