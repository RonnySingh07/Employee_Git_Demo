package com.example.demo.exception;

//whenever we are trying to fetch invalid data now change in serviceimpl
public class EmployeeNotFound extends Exception{
	
	public EmployeeNotFound(String message) {
		super(message);
	}

}
