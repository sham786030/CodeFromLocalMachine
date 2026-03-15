
public class ReverseSentesnse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String stringTobeReverse="Ham hai rahi pyar ke";
		String s1[]=stringTobeReverse.split(" ");
		for(int i=s1.length-1;i>=0;i--)
		{
			System.out.println(s1[i]);
			
		}

	}


}
