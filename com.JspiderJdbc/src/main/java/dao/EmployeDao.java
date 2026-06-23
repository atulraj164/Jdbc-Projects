package dao;

import com.JspiderJdbc_Servlet_controler.JdbcEmployeConnection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class EmployeDao {
	
      public boolean insertEmploye(Statement employeStatment) {
    	  Scanner sc=new Scanner(System.in);
    	  int id;
  		String name;
  		String email;
  		String password1;
  		long salary;
  		java.sql.Date doj;
  		try {
  		System.out.println("enter employename");
  		name =sc.nextLine();
  		System.out.println("enter employe id");
  		id =sc.nextInt();
  		sc.nextLine();
  		System.out.println("enter employe email");
  		email =sc.nextLine();
  		System.out.println("enter employe password");
  		password1 =sc.nextLine();
  		System.out.println("enter employe salary");
  		salary =sc.nextLong();
  		sc.nextLine();
  		System.out.println("enter employe date of joining in 'year-month-day' format");
  		String date=sc.nextLine();
  		doj=java.sql.Date.valueOf(date);
  		}catch(Exception e) {
  			System.out.println("wrong input renter");
  			System.out.println("enter employename");
  	  		name =sc.nextLine();
  	  		System.out.println("enter employe id");
  	  		id =sc.nextInt();
  	  		sc.nextLine();
  	  		System.out.println("enter employe email");
  	  		email =sc.nextLine();
  	  		System.out.println("enter employe password");
  	  		password1 =sc.nextLine();
  	  		System.out.println("enter employe salary");
  	  		salary =sc.nextLong();
  	  		sc.nextLine();
  	  		System.out.println("enter employe date of joining in 'year-month-day' format");
  	  		String date=sc.nextLine();
  	  		doj=java.sql.Date.valueOf(date);
  			
  		}
  		
  		try {
  		
  			/*String InsertEmploye="INSERT INTO employe(id, name, email, password, salary, doj) " +
                    "VALUES(102, 'nagaswamy', 'nagaswamy@gmail.com', '12345', 50000, '2026-06-22')";
			int insert=employeStatment.executeUpdate(InsertEmploye);
			if(insert>0) {
				System.out.println("update succesful");
			}else {
				System.out.println("update fail");

			}*/
  			
  			
  			
  		String query = "INSERT INTO employe(id, name, email, password, salary, doj) VALUES("
  		        + id + ", '"
  		        + name + "', '"
  		        + email + "', '"
  		        + password1 + "', "
  		        + salary + ", '"
  		        + doj + "')";

  		int update=employeStatment.executeUpdate(query);
  		if(update>0) {
  			return true;
  		}else {
  			return false;
  		}
  		
  		}catch(SQLException e) {
  			 e.printStackTrace();
  			 return false;
  		}
  		
    	   
      }
}
