package dao;

import java.sql.SQLException;
import java.sql.Statement;

public class DeleteEmploye {
	
  public boolean delete(Statement employeStatement ) {
	  try {
	  String DeleteEmploye="DELETE from employe where id=102";
		employeStatement.executeUpdate(DeleteEmploye);
	  }catch(SQLException e) {
		  e.printStackTrace();
		  return false;
	  }
	  return true;
  }
}
