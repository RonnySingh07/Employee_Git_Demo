package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.model.Employee;

//we use interface for abstraction -->later we can reuse it
public interface EmployeeRepository extends JpaRepository<Employee, Integer>{//class name,parameter typpe of particular class in wrapper class

	// crud operation-->performing
	//-->use persist()-->to insert query-->merge()-->to
	// update-->find-->to fetch()-->these all are for 1 row data operation
	// only-->then createQuery()-->for multi row operation-->-->

	// save employee to database-->dml operation

	//why removed EmployeeImpl-->becoz developer already implemented /defined the implementation in JpaRepository interface
	
	
	//createQuery()-->multi row operation
	@Query("select e from Employee e where e.empDesg=?1")
	public abstract List<Employee> getEmployeeByDesg(String empDesg);

	@Query("select e from Employee e where e.empSal between?1 and ?2")
	public abstract List<Employee> getEmployeeBetweenSal(int intialSal, int finalSal);// we can we take between the salary so 2
																				// parameter

}



//Repository
//crud repository-->to perform basic crud operation they have given only crud operation given 
//jpa repository-->crud repository's child is jpa repository-->like sorting we go for jpa
//jparepository is interface


