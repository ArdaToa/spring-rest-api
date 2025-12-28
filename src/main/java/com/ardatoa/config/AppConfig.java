package com.ardatoa.config;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.ardatoa.model.Employee;

@Configuration
public class AppConfig {

	@Bean
	public List<Employee> employeeList(){
		List<Employee> employeeList = new ArrayList<>();
		employeeList.add(new Employee("1", "Arda", "Toa"));
		employeeList.add(new Employee("2", "Akın", "Kaya"));
		employeeList.add(new Employee("3", "Boran", "Avcı"));
		employeeList.add(new Employee("4", "Emirhan", "Çetin"));
		employeeList.add(new Employee("5", "Enes", "Bayram"));
		
		return employeeList;
	}
}
