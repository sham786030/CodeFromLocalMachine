package latest.programming;

import static org.junit.Assert.assertEquals;

import org.junit.*;
public class AddSubMulTest {
	
		public static void main(String[] args) {
			
			private final AddSubMul addSubMul = new AddSubMul();
			
			// Test addition	
			@Test
			void testAdd() {
				int result = addSubMul.add(5, 3);
				assertEquals(8, result, "Addition result should be 8");
			}
			
		
	}

	

}
