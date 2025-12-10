package com.spboot;



import java.util.List;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.spboot.controller.ControllerService;
import com.spboot.model.Employee;

@SpringBootApplication
public class SpringBootMiniProjectApplication {

   
    

	public static void main(String[] args) {
		try(ConfigurableApplicationContext ctx= SpringApplication.run(SpringBootMiniProjectApplication.class, args);){
			ControllerService service = ctx.getBean(ControllerService.class);
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter Designation1");
			String desg1=sc.next();
			System.out.println("Enter Designation2");
			String desg2=sc.next();
			System.out.println("Enter Designation3");
			String desg3=sc.next();
			
			try{
				List<Employee> list=service.showAllEmployeesByDesgs(desg1, desg2, desg3);
				list.forEach(emp->System.out.println(emp));
				
			}catch(Exception e) {
			System.out.println("Internet Connection Problem Try Again"+e.getMessage());
			e.printStackTrace();
			}
			ctx.close();
		}
	}

}
