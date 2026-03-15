
public class ObjectSerializationDeserialization {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Serialization and Deserialization in Java
		// Serialization is the process of converting an object into a byte stream,
		// which can then be saved to a file or transmitted over a network.
		// Deserialization is the reverse process, where the byte stream is converted back
		// into an object.
		// To serialize an object, the class must implement the Serializable interface.
		// The Serializable interface is a marker interface, meaning it does not contain any
		// methods. It is used to indicate that a class can be serialized.
		// To deserialize an object, the class must have a no-argument constructor.
		// The class must also have the same serialVersionUID as the serialized object.
		// The serialVersionUID is a unique identifier for the class, which is used to
		// ensure that the class is compatible with the serialized object.
		// If the class does not have a serialVersionUID, the Java runtime will generate one
		// based on the class name, package name, and other factors. However, it is recommended
		//Java code to demonstrate serialization and deserialization
		
		try {
			// Create an object to be serialized
			MyObject obj = new MyObject("Hello, World!", 42);
			
			// Serialize the object
			java.io.FileOutputStream fileOut = new java.io.FileOutputStream("myObject.ser");
			java.io.ObjectOutputStream out = new java.io.ObjectOutputStream(fileOut);
			out.writeObject(obj);
			out.close();
			fileOut.close();
			System.out.println("Serialized data is saved in myObject.ser");

			// Deserialize the object
			java.io.FileInputStream fileIn = new java.io.FileInputStream("myObject.ser");
			java.io.ObjectInputStream in = new java.io.ObjectInputStream(fileIn);
			MyObject deserializedObj = (MyObject) in.readObject();
			in.close();
			fileIn.close();

			System.out.println("Deserialized Object:");
			System.out.println("Message: " + deserializedObj.getMessage());
			System.out.println("Number: " + deserializedObj.getNumber());

		} catch (Exception e) {
			e.printStackTrace();
		}
		

	}

}
