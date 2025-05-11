
public class FinacciSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int prev=0;
		//int b=1;
		int next=1;
		//int n=5;
		int sum=0;
		//System.out.print(prev+","+next+",");
		for(int i=0;i<=10;i++) {
			
			System.out.print(next+",");
			sum=prev+next;
			prev=next;
			next=sum;
			
		}

	}

}
