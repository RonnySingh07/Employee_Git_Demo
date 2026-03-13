package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import lombok.RequiredArgsConstructor;




//@getter and @setter using remove and line of code and make program setter 
	//these 4 annotation is equal to @Data
	/*
	 * @Getter//it will add getter setter to the class
	 * 
	 * @Setter
	 * 
	 * @ToString
	 * 
	 * @EqualsAndHashCode
	 */
	@Data
	@AllArgsConstructor
	@RequiredArgsConstructor
//getting db connection and we have to tell in application properties
@Entity//-->mapped to Employee table using this
@Table(name="cts_emp_info")//we can give our own table name manually using this annotation which is there in jpa in jakarta-->optional but entity is compulsory
public class Employee {//by default class name in lower name automatically
	@Id//-->every variable which we want to make unique key this annotation used above that
	@Column(name="empno")//optional to rename the column->to specify the specific length use ,length
	//@GeneratedValue//-->by default it generate  value before id start and it start from 1
	@Min(value = 1, message = "Empid Cannot Be Negative")  //validate id should not less than 1, message->anything
	
	private int empId;
	@NotBlank(message = "Emp Nmae cannot be empty/Blank/Null")
	@Column(name="ename",nullable = false,length=10)//-->like using constraint in java
	@Size(min=6,max=15,message="name length must be(6,15)")
	private String empName;
	
	@Min(value = 10000,message = "salary cannot be below 10000")
	@Max(value = 100000,message = "salary cannot be above 100000")
	private int empSal;
	@NotBlank(message = "Designation cannot null/empty")
	private String empDesg;
	
	
	
	
	
}
