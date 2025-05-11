
public class StringCharCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="shamim";
		int cnt=0;
		int j=1;
		
		//System.out.println(null);
		char a[]=str.toCharArray();
		for(int i=0;i<=a.length;i++) {
			if(a[i]==a[j]) {
				cnt++;
				
			}
			j++;
			System.out.println(a[i]+" "+cnt);
		}
				

	}

}
