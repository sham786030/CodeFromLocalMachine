import java.io.*;

public class CommonWordCountBetweenTwoFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		File file=new File("d://abc.txt");
		FileReader fileReader = null;
		try {
			fileReader = new FileReader(file);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		BufferedReader br=new BufferedReader(fileReader);
		try {
			String st; 
			  while ((st = br.readLine()) != null) 
			    System.out.println(st); 
			  }
		 catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
