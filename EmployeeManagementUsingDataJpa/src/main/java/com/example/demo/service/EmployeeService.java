package com.example.demo.service;

import java.util.List;

import com.example.demo.exception.EmployeeNotFound;
import com.example.demo.model.Employee;

public interface EmployeeService {
	
	public abstract String saveEmployee(Employee employee);
	
	public abstract String updateEmployee(Employee employee);// persist()

	public abstract String deleteEmployee(int empId);// merge()

	public abstract Employee getEmployee(int empId) throws EmployeeNotFound;// remove()

	public abstract List<Employee> getAllEmployee();// find()-->list for multiple record or we can use set also-->createQuery("query")

	public abstract List<Employee> getEmployeeByDesg(String empDesg);

	public abstract List<Employee> getEmployeeBetweenSal(int intialSal, int finalSal);

}
