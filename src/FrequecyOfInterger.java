import java.util.Scanner;

public class FrequecyOfInterger {

	public static void main(String[] args) {
		int t, i, j, len, count=0;
		int arr[]= {1,2,3,4,5,5,1,2,6};
		len=arr.length;
       /* Scanner in = new Scanner(System.in);
        System.out.println("Enter number of elements to insert in an array: ");
        //len = in.nextInt();
        
        //int[] arr = new int[len];
        System.out.println("Enter elements to insert in an array: ");
        for(i=0;i<len;i++)
        {
            t = in.nextInt();
            arr[i] = t;
        }*/
        System.out.println("\n");
        for(i=0;i<len;i++)
        {
            count=1;
            for(j=i+1;j<len;j++)
            {
                //if(arr[i]==arr[j] && arr[i]!='\0')
            	if(arr[i]==arr[j])	
                {
                    count++;
                    arr[j] = '\0';
                }
            }
            if(arr[i]!='\0')
            {
                System.out.println(arr[i] + " is " + count + " times.\n");
                //System.out.print(" "+arr[i]);//Removing duplicates from array
            }
            
        } 
        
	}
	

}

