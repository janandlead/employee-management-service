package com.durgasoft.employee;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.core.env.Environment;

import com.durgasoft.employee.controller.Employee;

@SpringBootApplication
public class EmployeeManagementServiceApplication {

	public static void main(String[] args) {
	ApplicationContext applicationContext =	SpringApplication.run(EmployeeManagementServiceApplication.class, args);
//	Employee employee=applicationContext.getBean(Employee.class);
//	employee.display();
	
	System.out.println(applicationContext.containsBean("employee"));
	
	System.out.println("count "+applicationContext.getBeanDefinitionCount());
	
	String[] lisOfBeans= applicationContext.getBeanDefinitionNames();
	
	for(String beanName : lisOfBeans) {
		System.out.println("Bean Name: "+beanName);
	}
	
	
	System.out.println("Prototype :"+applicationContext.isPrototype("employee"));
	System.out.println("Singleton :"+applicationContext.isSingleton("employee"));
	
	
	Environment environment= applicationContext.getEnvironment();
	System.out.println("server port :" +environment.getProperty("server.port"));
	

	
	}
	

}
