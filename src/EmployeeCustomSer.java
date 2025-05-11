import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EmployeeCustomSer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List <EmployeeCustom> employee=new ArrayList<EmployeeCustom>();
		employee.add(new EmployeeCustom(200, "Shamim", 2));
		employee.add(new EmployeeCustom(2000, "Bablu", 1));
		employee.add(new EmployeeCustom(500, "Amit", 4));
		Comparator<EmployeeCustom> cr=new Comparator<EmployeeCustom>() {
			
			@Override
			public int compare(EmployeeCustom o1, EmployeeCustom o2) {
				// TODO Auto-generated method stub
				if(o1.getSalary()>o2.getSalary())
				return 1;
				else
				return -1;
			}
		};
		Collections.sort(employee,cr);
		for(EmployeeCustom e:employee) {
			System.out.println(e.getSalary()+" "+e.getEmpid()+"  "+e.getEmpname());
			
		}

	}

}
/*2000 1  Bablu
500 4  Amit
200 2  Shamim*/