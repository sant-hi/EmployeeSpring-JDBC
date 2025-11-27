package com.spring;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
	@Autowired//create an object of the specified class
	private UserRepository userRepository;
	
	//implementing the crud operations
	//creating new user -- insert operation
	
	public void createEmp(Employee emp) {
		userRepository.createEmp(emp);
	}
	
	//Fetching all users --select * operation
	public List<Employee> getAllEmp(){
		return userRepository.getAllEmp();
	}
	
	//Fetching specific user by ID -- Select specific operation
	public Employee getEmpByID(int id) {
		return userRepository.getEmpByID(id);
	}
	//Update the name of user -- update operation
	public void updateEmpByID(String name,int id) {
		userRepository.updateEmpByID(name, id);
	}
	//delete the user -- delete operation
	public void deleteEmpByID(int id) {
		 userRepository.deleteEmpByID(id);
	}
}
