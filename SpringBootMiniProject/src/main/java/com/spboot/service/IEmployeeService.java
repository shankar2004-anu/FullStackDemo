package com.spboot.service;

import java.util.List;

import com.spboot.model.Employee;

public interface IEmployeeService {
    public List<Employee> fetchEmployeByDesgs(String desg1,String desg2,String desg3)throws Exception;
}
