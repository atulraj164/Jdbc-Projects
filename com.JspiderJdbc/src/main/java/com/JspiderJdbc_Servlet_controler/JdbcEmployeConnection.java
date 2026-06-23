package com.JspiderJdbc_Servlet_controler;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JdbcEmployeConnection {
       public static Connection getEmployeConnection() {
    	   try {
   			
   			Class.forName("com.mysql.cj.jdbc.Driver");
   			
   			String url="jdbc:mysql://localhost:3306/jdbc-a15";
   			String user="root";
   			String password="root";
   			
   		Connection connection =DriverManager.getConnection(url,user,password);
   		    return connection;

    	   }catch(ClassNotFoundException | SQLException e) {
    	   return null;
       }
    	   
    	   
       }
}
