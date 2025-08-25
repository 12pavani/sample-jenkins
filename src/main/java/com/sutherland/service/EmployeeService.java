package com.sutherland.service;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.sutherland.beans.Employee;


@Service
public class EmployeeService {
	static List<Employee> emplist;
	static {
		emplist = Arrays.asList(
				new Employee(302, "reactjs", 7000),
		new Employee(101, "sutherland", 5000),
		new Employee(201, "james gosling", 8000));
	}
	
	public List<Employee> getEmployeeList() {
		return emplist;
	}
}
