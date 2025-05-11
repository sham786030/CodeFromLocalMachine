public class NoSuchMethodError1 {
    public static void main(String[] args) {
    	NoSuchMethodError1 example = new NoSuchMethodError1();
        example.oldMethod();  // Assuming oldMethod() was removed after compilation
    }

    /*
    public void oldMethod() { 
    	System.out.println("Inside oldMethod");
    } // Method was removed
    
    */
}
