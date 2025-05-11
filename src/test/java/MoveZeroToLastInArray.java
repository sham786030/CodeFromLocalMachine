package test.java;

public class MoveZeroToLastInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {2,0,3,4,0,6,9,0,3,0};
		int j=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=0) {
				arr[i]=arr[j];
			}	
		}
		System.out.println();
		

	}

}
