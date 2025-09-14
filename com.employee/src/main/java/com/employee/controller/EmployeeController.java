package com.employee.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

import com.employee.entity.Employee;
import com.employee.service.EmployeeService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@Controller
public class EmployeeController {

	@Autowired
	EmployeeService service;
	@GetMapping("/openAddEmployee")
	public String openAddEmployee() {
		return "addEmployee";
	}
	
	@PostMapping("/addEmployee")
	public String addEmployee(@ModelAttribute Employee emp) {
//		System.out.println(emp);
		service.addEmployee(emp);
		return "index";
	}
	
	
}
