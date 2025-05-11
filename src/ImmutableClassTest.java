
final class ImmutableClassEmploee{
	private int empid;
	private Double salary;
	private String name;
	public ImmutableClassEmploee(int empid, Double salary, String name) {
		super();
		this.empid = empid;
		this.salary = salary;
		this.name = name;
	}
	@Override
	public String toString() {
		return "ImmutableClassEmploee [empid=" + empid + ", salary=" + salary + ", name=" + name + "]";
	}
	public int getEmpid() { 
		return empid;
	}
	public Double getSalary() {
		return salary;
	}
	public String getName() {
		return name;
	}
	

}

class ImmutableClassTest{
	
	public static void main(String[] args) {
		ImmutableClassEmploee immutableClassEmploee=new ImmutableClassEmploee(101,(double) 20000,"Shamim");		
		//immutableClassEmploee.empid=20;
		int empid= immutableClassEmploee.getEmpid();
		String name=immutableClassEmploee.getName();
		Double salary=immutableClassEmploee.getSalary();
		System.out.println("Empid: "+empid+" Name :"+name+" Salary :"+salary);
		
	}
}

/*Rule #	Description
1	Make the class final so it cannot be extended.
2	Make all fields private and final.
3	Don't provide setters (no mutators).
4	Initialize fields only once via constructor.*/

/*Output: Empid: 101 Name :Shamim Salary :20000.0*/