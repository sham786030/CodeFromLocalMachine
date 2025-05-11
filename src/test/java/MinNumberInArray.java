package test.java;

public class MinNumberInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {2,10,3,4};
		int min=arr[0];
		for(int i=1;i<arr.length;i++) {
			if(arr[i]<min) {
				min=arr[i];
			}
			
		}
		System.out.println(min);

	}

}
