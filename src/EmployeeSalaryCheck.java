import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class EmployeeSalaryCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Employee> emplArrayList=new ArrayList<Employee>();
		emplArrayList.add(new Employee("Shamim",1000));
		emplArrayList.add(new Employee("Sunny", 2000));
		emplArrayList.add(new  Employee("Ashutosh", 3000));
		Predicate<Employee> p=e->e.salary>1000;
		List<Employee> l1=emplArrayList.stream().filter(p).collect(Collectors.toList());
		
		for(Employee e2: l1) {
			System.out.println(e2.getName()+" :: "+e2.getSalary());
		}
		for(Employee e1:emplArrayList) {
			if(p.test(e1)) {
				System.out.println(e1.name+"  "+e1.salary);
			}
			
		}

	}

}
