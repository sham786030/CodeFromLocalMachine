
public class FindMissingNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i;
		int j=0;
		int array[]= {1,2,3,4,5,6,7,8,10,12};
		int maxArrayIndex=array.length-1;
		int maxLastValue=array[maxArrayIndex];
		
		for( i=0;i<maxLastValue;i++) {
			if(array[i]==(j=j+1)) {
				
			//System.out.println("Number is: "+array[i]);
			}
			else {
				System.out.println("Missing number is : "+j);
				break;
			}
		}
		
		/*method-2*/
		int array1[]= {1,2,3,4,5,6,7,8,10,12};
		
		//System.out.println("maxLastValue "+maxLastValue);
		
	}

}
//op: Missing number is : 9
