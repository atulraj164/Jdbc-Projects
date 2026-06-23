package dao;

import java.sql.SQLException;
import java.sql.Statement;

public class UpdateEmploye {
   
	
	public boolean update(Statement employeStatement){
		
		try {
	String UpdateEmploye="update employe set name='chetan babu' where id=102" ;
	
	 int update=employeStatement.executeUpdate(UpdateEmploye);
	
	if(update>0) {
		System.out.println("update succesful");
	}else {
		System.out.println("update fail");
	}
		}catch(SQLException e) {
			e.printStackTrace();
			return false;
		}
		
		return true;
	}
}
