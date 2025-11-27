
package com.spring;

import java.util.List;
import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
       ApplicationContext applicationContext =new AnnotationConfigApplicationContext(AppConfig.class);
       UserService userService =applicationContext.getBean(UserService.class);
       Scanner sc = new Scanner(System.in);
       
       /*
        Users u = new Users();
        System.out.print("Enter the name:");
        u.setName(sc.next());
        System.out.print("Enter the email:");
        u.setEmail(sc.next());
        
        userService.createUser(u);
        */
       
       List<Employee> allUsers= userService.getAllEmp();
       for(int i=0;i<allUsers.size();i++) {
    	   Employee emp= allUsers.get(i);
    	   System.out.println(emp.getEid()+"---"+emp.getE_name()+"---"+emp.getEmail()+"---"+emp.getDesc()+"---"+emp.getCompany()+"---"+emp.getPhone());
       }
       System.out.println("-------------------");
       
       System.out.println("Enter emp id to be searched:");
       Employee emp =userService.getEmpByID(sc.nextInt());
       System.out.println(emp.getEid()+"---"+emp.getE_name()+"---"+emp.getEmail()+"---"+emp.getDesc()+"---"+emp.getCompany()+"---"+emp.getPhone());	   System.out.println("-----------------------------");
	   
	   System.out.println("Enter new name:");
	   String name=sc.next();
	   System.out.println("Enter id:");
	   int eid=sc.nextInt();
	   
	   userService.updateEmpByID(name, eid);
	   System.out.println("data updated");
	   
	   System.out.println("------------");
	   System.out.println("Enter the id:");
	   userService.deleteEmpByID(sc.nextInt());
	   System.out.println("data deleted");
	   
    }
}

