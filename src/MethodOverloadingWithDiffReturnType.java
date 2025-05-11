
public class MethodOverloadingWithDiffReturnType {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//We cannot overload by return type. This behavior is the same in C++.

	}
	public int add(int a, int b) {
		
		int sum=a+b;
		return sum;
	}
	public float add(int a, int b) {
		
		int sum=a+b;
		return sum;
	}
	public float add(float a, int b) {
		
		float sum=a+b;
		return sum;
	}

}
