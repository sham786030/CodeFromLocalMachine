
public class ObjectCreationCountUsingInstanceBlock {
	static int count=0;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ObjectCreationCountUsingInstanceBlock countUsingInstanceBlock=new ObjectCreationCountUsingInstanceBlock();
		ObjectCreationCountUsingInstanceBlock countUsingInstanceBlock2=new ObjectCreationCountUsingInstanceBlock();
		

	}
	public ObjectCreationCountUsingInstanceBlock() {
		// TODO Auto-generated constructor stub
		System.out.println("Inside default constructor");
	}
	{ count++;
		System.out.println("instance block1 : "+count);
	}
	{
		System.out.println("instance block2 : "+count);
	}

}
