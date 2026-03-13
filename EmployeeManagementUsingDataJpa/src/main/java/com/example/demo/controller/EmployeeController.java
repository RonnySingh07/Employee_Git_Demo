package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
//import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.exception.EmployeeNotFound;
import com.example.demo.model.Employee;
import com.example.demo.service.EmployeeService;


//like API
@RestController   //combination of 2 controller and response body
@RequestMapping("/employee") // some url inside it
public class EmployeeController {// http://localhost:1234/employees-->employee url

	@Autowired  //from java5.0 version it is optional-->where service 
	EmployeeService service;
	
	@GetMapping("/message") // by default it is get-->url-https://localhost:1234/employee/message
	@ResponseBody//to get response from server to restcontrol
	public String getMessage() {
		return "leave us we are getting sleep!!!";
	}
	
	
	//consume json data and use json data
	// method for add employee
	@PostMapping("/save") // http://localhost:1234/employee/save
	public String createEmployee(@RequestBody @Validated Employee employee) {//access like id from user ->convert into java //request->by default it return jackson/json where ever end user send request that convert into java object and return the output //@validated use to tell save with validation that used in employee java
		return service.saveEmployee(employee);

	}
	
	
	//method for update-->this is endpoint of api not api
	@PutMapping("/update") // http://localhost:1234/employee/update
	public String updateEmployee(@RequestBody Employee employee) {//access like id from user ->convert into java  
		return service.updateEmployee(employee);

	}
	
	//delete
	@DeleteMapping("/delete/{id}") // http://localhost:1234/employee/delete/123
	public String removeEmployee(@PathVariable("id") int empId) {//access like id from user ->convert into java  //pathvariable -->whatever url we are sending bound it to method variable
		return service.deleteEmployee(empId);

	}
	
	//get method
	@GetMapping("/fetch/{id}") // http://localhost:1234/employee/fetch/123
	public Employee getEmployee(@PathVariable("id") int empId) throws EmployeeNotFound {//access like id from user ->convert into java  
		return service.getEmployee(empId);

	}
	
	
	//fetch all
	@GetMapping("/fetchAll") // http://localhost:1234/employee/fetchAll
	public List<Employee> getAllEmployee() {//access like id from user ->convert into java  
		return service.getAllEmployee();

	}
	
	//fetch by desg
	@GetMapping("/fetchAllByDesg/{empDesg}") // http://localhost:1234/employee/fetchAllByDesg
	public List<Employee> getEmployeeDesg(@PathVariable("empDesg") String empDesg) {//access like id from user ->convert into java  
		return service.getEmployeeByDesg(empDesg);

	}
	
	//fetch between
	@GetMapping("/fetchAllBetween") // http://localhost:1234/employee/fetchAllBetween?sal1=123&sal2=980
	public List<Employee> getEmployeeBetween(@RequestParam("sal1") int intialSal,@RequestParam("sal2") int finalSal) {//access like id from user ->convert into java  
		return service.getEmployeeBetweenSal(intialSal,finalSal);

	}
	
	
	
	
	

}
