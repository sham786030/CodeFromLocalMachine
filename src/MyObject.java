import java.io.Serializable;

public class MyObject implements Serializable {

	public MyObject(String string, int i) {
		// TODO Auto-generated constructor stub
		System.out.println("MyObject constructor called with string: " + string + " and int: " + i);
		
	}

	public String getMessage() {
		// TODO Auto-generated method stub
		return "Hello from MyObject!";
	}

	public String getNumber() {
		// TODO Auto-generated method stub
		return 	"42";
	}
	
	

}
