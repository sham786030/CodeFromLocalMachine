
public class AddSubMul {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int add= add(10, 20);
		int sub= subtract(20, 10);
		int mul= multiply(10, 20);
		int div= divide(20, 10);
		System.out.println("Addition: " + add);
		System.out.println("Subtraction: " + sub);
		System.out.println("Multiplication: " + mul);
		System.out.println("Division: " + div);
		
		//write a test case to test the above methods
		

	}
	
	public static int add(int a, int b) {
		return a + b;
	}
	public static int subtract(int a, int b) {
		return a - b;
	}
	public static int multiply(int a, int b) {
		return a * b;
	}
	public static int divide(int a, int b) {
		if (b == 0) {
			throw new ArithmeticException("Division by zero is not allowed.");
		}
		return a / b;
	}

}
