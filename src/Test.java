import java.util.List;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String string= "DDDYYRRDD";
		StringBuilder sb = new StringBuilder();
		//Output 3D2Y2R2D
		int count = 1;
		for (int i = 1; i < string.length(); i++) {
			if (string.charAt(i) == string.charAt(i - 1)) {
				count++;
			} else {
				sb.append(count).append(string.charAt(i - 1));
				count = 1;
			}
		}
		sb.append(count).append(string.charAt(string.length() - 1));
		System.out.println(sb.toString());
		//Code to write parallel stream example
		List<String> list = Arrays.asList("A", "B", "C", "D", "E");
		list.stream()
			.parallel()
			.peek(item -> {
				System.out.println("Processing item: " + item + " in thread: " + Thread.currentThread().getName());
			})
			.map(item -> item.toLowerCase())
			.filter(item -> item.startsWith("a") || item.startsWith("b"))
			.distinct()
			.sorted()	
			.limit(3)	
			.collect(Collectors.toList())
			.forEach(item -> {
				System.out.println("Processing item: " + item + " in thread: " + Thread.currentThread().getName());
			});

	}

}
