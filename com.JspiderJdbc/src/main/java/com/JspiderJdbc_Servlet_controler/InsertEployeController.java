package com.JspiderJdbc_Servlet_controler;
 
import dto.EmployePojo;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import java.util.Scanner;

import dao.DeleteEmploye;
import dao.EmployeDao;
import dao.UpdateEmploye;
import dto.EmployePojo;
public class InsertEployeController {
    public static void main(String[] args) {
    	//step-1 import jdbc package
    		try {
			//step 2 load driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			String url="jdbc:mysql://localhost:3306/jdbc-a15";
			String user="root";
			String password="root";
			//step3- create connection
			Connection connection =DriverManager.getConnection(url,user,password);
			//System.out.println(connection);
			
			//step 4-create statment
			
		    Statement statment= connection.createStatement();
			
			
			JdbcEmployeConnection employeConnection=new JdbcEmployeConnection();
			
			Connection Employeconnection=employeConnection.getEmployeConnection();
			Statement employeStatment=Employeconnection.createStatement();
			
	
			
			//employe update
			
		     /*UpdateEmploye ue=new UpdateEmploye();
			 boolean isupdated=ue.update(employeStatment);
			*/
			
			//delete employe
			
			/*DeleteEmploye de=new DeleteEmploye();
			de.delete(employeStatment);*/
			
			EmployeDao empEntry=new EmployeDao();
			boolean isEnter=empEntry.insertEmploye(employeStatment);	
			if(isEnter) {
				System.out.println("Inserted succesfully");
			}else {
				System.out.println();
			}
			//step 5
				
			    //display query
				String displayEmployeQuery="select * from employe";
				
				
				
				ResultSet resultset=statment.executeQuery(displayEmployeQuery);
				
				while(resultset.next())
				{
				int id=resultset.getInt("id");
				String name=resultset.getString("name");
				String email=resultset.getString("email");
				String password1=resultset.getString("password");
				long salary=resultset.getLong("salary");
				java.sql.Date doj=resultset.getDate("doj");
				
				
				
				EmployePojo employe=new EmployePojo();
				 employe.setName(name);
				 employe.setId(id);
				 employe.setEmail(email);
				 employe.setDoj(doj);
				 employe.setPassword1(password1);
				 employe.setSalary(salary);			 
				System.out.println(employe.toString());
				}
				
		
		}
		catch(ClassNotFoundException | SQLException e) {
			 e.printStackTrace();
		}
	}
}
