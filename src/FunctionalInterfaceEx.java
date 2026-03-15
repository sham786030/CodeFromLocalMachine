
public class FunctionalInterfaceEx{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Interf interf=n->n*n;
		Sum sum=(m,q)->m+q;
		System.out.println(sum.sum(5,10));
        System.out.println(interf.sqrt(4));
	}
	

	}
@FunctionalInterface
interface Interf{
	public int sqrt(int n);
}
@FunctionalInterface
interface Sum
{
 public int sum(int s,int t) ;
	// TODO Auto-generated method stub
	


}
