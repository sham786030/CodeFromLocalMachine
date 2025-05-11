
public class FactorialUsingRecursion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=5;
		int factorial=1;
		int factorialByFun=1;
		//5*4*3*2*1
		for(int i=1;i<=n;i++) {
			factorial=factorial*i;
		}
		System.out.println(factorial);
		//calling function
		factorialByFun=factorial(n);
		

	}
	
public static int factorial(int n) {
	
	int factorial=1;
	factorial=n*factorial(n-1);//5*4
	return factorial;
}

}
