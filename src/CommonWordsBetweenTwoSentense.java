import java.util.Arrays;
import java.util.List;

public class CommonWordsBetweenTwoSentense {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 String first = "hello world shamim today ";
		    String second = "Yet another hello hello world ly day today shamim";
            String s2[]=first.split(" ");
            String s3[]=second.split(" ");
            for(int i=0;i<s2.length;i++)
            {
            	for(int j=0;j<s3.length;j++)
            	{
            		if(s2[i].equals(s3[j]))
            		   System.out.println(""+s2[i]);
            	}
            }
            System.out.println(s2.toString());
		    //split the second string into words
		    List<String> wordsOfSecond = Arrays.asList(second.split(" "));
            System.out.println("============ "+wordsOfSecond);
            
	}

}
/*hello
hello
world
shamim
today
[Ljava.lang.String;@5d22bbb7
[Yet, another, hello, hello, world, ly, day, today, shamim]*/