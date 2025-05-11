package optional;

import java.util.Optional;

public class TestOptional {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Optional<String>  optionnal= Optional.of("Shamim");
		System.out.println(optionnal.isEmpty());
		System.out.println(optionnal.isPresent());
		System.out.println(optionnal.orElse("Shamim1"));

	}

}
