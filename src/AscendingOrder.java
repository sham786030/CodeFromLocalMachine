public class AscendingOrder
{
    public static void main(String[] args) 
    {
        int n, temp;
        
        //Scanner s = new Scanner(System.in);
        //System.out.print("Enter no. of elements you want in array:");
        //n = s.nextInt();
        int a[] = {-1,2,3,4,5,6,-2};
     
        for (int i = 0; i < a.length; i++) 
        {
            for (int j = i + 1; j < a.length; j++) 
            {
                if (a[j] > a[i]) 
                {
                    temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }
        }
        System.out.print("Descending Order:");
        for (int i = 0; i < a.length - 1; i++) 
        {
            System.out.print(a[i] + ",");
        }
        //System.out.print(a[n - 1]);
    }
}
//Output 
//Descending Order:6,5,4,3,2,-1,

