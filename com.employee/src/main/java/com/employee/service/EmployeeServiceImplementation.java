package com.employee.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.entity.Employee;
import com.employee.repository.EmployeeRepository;

@Service
public class EmployeeServiceImplementation 
          implements EmployeeService
{

	@Autowired
	EmployeeRepository repo;
	@Override
	public void addEmployee(Employee emp) {
		repo.save(emp);
		
	}

}
