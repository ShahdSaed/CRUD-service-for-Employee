package com.example.springLap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class SpringLapApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringLapApplication.class, args);
                ConfigurableApplicationContext appc = new ClassPathXmlApplicationContext("/config/beans.xml");
                
                EmployeeService service = appc.getBean(EmployeeService.class);
                
                Department dept1 = new Department(1, "Software");
                Department dept2 = new Department(2, "Hardware");
                service.createEmployee(new Employee(101, "Shahd", 20000, dept1));
                service.createEmployee(new Employee(102, "Shosh", 20000, dept2));
                
                service.listEmployees();
                
                service.createEmployee(new Employee(103, "Shahod", 20000, dept2));
                service.deleteEmployee(101);
                
                service.listEmployees();
                
                appc.close();
                
        }
}
        
