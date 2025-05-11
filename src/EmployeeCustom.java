
public class EmployeeCustom {
	int salary;
	String empname;
    int empid;
	public int getSalary() {
		return salary;
	}
	public EmployeeCustom(int salary, String empname, int empid) {
		super();
		this.salary = salary;
		this.empname = empname;
		this.empid = empid;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	public String getEmpname() {
		return empname;
	}
	public void setEmpname(String empname) {
		this.empname = empname;
	}
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + empid;
		result = prime * result + ((empname == null) ? 0 : empname.hashCode());
		result = prime * result + salary;
		return result;
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		EmployeeCustom other = (EmployeeCustom) obj;
		if (empid != other.empid)
			return false;
		if (empname == null) {
			if (other.empname != null)
				return false;
		} else if (!empname.equals(other.empname))
			return false;
		if (salary != other.salary)
			return false;
		return true;
	}
	
}
