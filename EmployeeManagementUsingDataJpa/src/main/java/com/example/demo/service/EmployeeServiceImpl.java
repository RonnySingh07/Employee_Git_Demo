package com.example.demo.service;

import java.util.List;
import java.util.Optional;

//import org.apache.catalina.startup.ClassLoaderFactory.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.exception.EmployeeNotFound;
import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;

import lombok.AllArgsConstructor;

//service layer only for business logic-> from repository to service and then service to controller-->now not using any business login in this but later we will use
//service->tell container to create object of employeeServiceImpl
@Service
//@AllArgsConstructor//alternative of autowired below
public class EmployeeServiceImpl implements EmployeeService{
	
	//userdefined so autowired-->predefined so persistence like in employee repository

	@Autowired//to inject the Employee Repository so autowired-->as going with constructor so no use of autowire
	
	 EmployeeRepository repository;
	

	@Override
	public String saveEmployee(Employee employee) {
		repository.save(employee);
		return "Employee Updated Sucessfully";

	}

	@Override
	public String updateEmployee(Employee employee) {
		repository.save(employee);
		return "Employee Updated Sucessfully";
	}
	@Override
	public String deleteEmployee(int empId) {
		repository.deleteById(empId);
	return "Employee Deleted";

	}

	@Override
	public Employee getEmployee(int empId) throws EmployeeNotFound {
		Optional<Employee> optional=repository.findById(empId);
		//Employee emp=optional.get();//where ever required we have to write like this
		//login
		if(optional.isEmpty()) {
			throw new EmployeeNotFound("No Employee Found With Given Id...");
		}else {
			return optional.get();	
		}
		
	}

	
	@Override
	public List<Employee> getAllEmployee() {
		return repository.findAll();

	}

	@Override
	public List<Employee> getEmployeeByDesg(String empDesg) {
		return repository.getEmployeeByDesg(empDesg);

	}

	@Override
	public List<Employee> getEmployeeBetweenSal(int intialSal, int finalSal) {
		return repository.getEmployeeBetweenSal(intialSal, finalSal);

	}
}
	