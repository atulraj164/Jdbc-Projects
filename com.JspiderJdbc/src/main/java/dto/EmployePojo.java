package dto;

public class EmployePojo {
	     int id;
		String name;
		String email;
		String password1;
		long salary;
		java.sql.Date doj;
		
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getPassword1() {
			return password1;
		}
		public void setPassword1(String password1) {
			this.password1 = password1;
		}
		public long getSalary() {
			return salary;
		}
		public void setSalary(long salary) {
			this.salary = salary;
		}
		public java.sql.Date getDoj() {
			return doj;
		}
		public void setDoj(java.sql.Date doj) {
			this.doj = doj;
		}
		
		@Override
		public String toString() {
		    return "EmployePojo{" +
		            "id=" + id +
		            ", name='" + name + '\'' +
		            ", email='" + email + '\'' +
		            ", password='" + password1 + '\'' +
		            ", salary=" + salary +
		            ", doj=" + doj +
		            '}';
		}
}
