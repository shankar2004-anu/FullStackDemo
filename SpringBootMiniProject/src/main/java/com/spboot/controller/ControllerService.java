package com.spboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.spboot.model.Employee;
import com.spboot.service.IEmployeeService;


@Controller()
public class ControllerService {
	@Autowired
   IEmployeeService service;
	public List<Employee> showAllEmployeesByDesgs(String desg1,String desg2,String desg3)throws Exception{
	List<Employee> list = service.fetchEmployeByDesgs(desg1, desg2, desg3);
return list;
	}
}
