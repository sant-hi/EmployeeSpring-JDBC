package com.spring;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
@Repository
public class UserRepository {
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	//creating new user -- insert operation
	public void createEmp(Employee emp) {
		String sql ="Insert into employee (e_name,email,desc,company,phone) values (?,?,?,?,?)"	;
		jdbcTemplate.update(sql,emp.getE_name(),emp.getEmail(),emp.getDesc(),emp.getCompany(),emp.getPhone());
	}

		//Fetching all users -- select * operation
	public List<Employee> getAllEmp() {
		String sql ="Select * from employee";
		return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Employee.class));
	}

		//Fetching specific user by ID -- select specific operation
	public Employee getEmpByID(int eid) {
		String sql= "select * from employee where eid=?";
		return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Employee.class),eid);
	}

		//update the name of user -- update operation
	public void updateEmpByID(String e_name,int eid) {
		String sql= "update Employee set e_name=? where eid=?";
		jdbcTemplate.update(sql,e_name,eid);
		
	}
	//delete the user -- delete operation
	public void deleteEmpByID(int eid) {
		String sql= "delete from Employee where eid=?";
		jdbcTemplate.update(sql,eid);
		
	}

	
	

}
