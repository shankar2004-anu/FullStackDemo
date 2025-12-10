package com.spboot.dao;

import java.util.List;

import com.spboot.model.Employee;

public interface IEmployeeDao {
    public List<Employee> getEmployeeByDesg(String desg1,String desg2,String desg3)throws Exception;
}

