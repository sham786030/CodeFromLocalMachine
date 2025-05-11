
public class ReverseStringUsingRecursion {

    public static void main(String[] args) {
        String str = "shamim";
        String reversed = reverseString(str);
        System.out.println("The reversed string is: " + reversed);
    }

    public static String reverseString(String str)
    {
        if (str.isEmpty())
            return str;
        //Calling Function Recursively
   String a=     str.substring(1);
char b=str.charAt(0);
String s3=a+b;
        return reverseString(str.substring(1)) + str.charAt(0);
    }
}