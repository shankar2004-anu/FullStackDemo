package com.spboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;  
import org.springframework.stereotype.Service;

import com.spboot.dao.EmployeeDao;
import com.spboot.model.Employee;
@Service
public class EmployeeService implements IEmployeeService {
   @Autowired
	EmployeeDao employeeDao;
	@Override
	public List<Employee> fetchEmployeByDesgs(String desg1, String desg2, String desg3) throws Exception {
		desg1=desg1.toUpperCase();
		desg2=desg2.toUpperCase();
		desg3=desg3.toUpperCase();
		List<Employee> list = employeeDao.getEmployeeByDesg(desg1, desg2, desg3);
		list.sort((n1,n2)->n1.getEno().compareTo(n2.getEno()));
		list.forEach(emp->{
		emp.setGrossSalary(emp.getSalary()+(emp.getSalary()*0.5));
		emp.setNetSalary(emp.getGrossSalary()-(emp.getGrossSalary()*0.2));
		});
	
		
		return list;
	}

}
