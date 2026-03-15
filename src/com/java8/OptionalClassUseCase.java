package com.java8;

import java.util.Optional;

public class OptionalClassUseCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] words = new String[10];
		words[0]="shamim0";
		words[1]="shamim1";
		words[2]="shamim2";
		words[3]="shamim3";
		words[4]="shamim4";
		words[5]="shamim5";
		
        Optional<String> checkNull
            = Optional.ofNullable(words[5]);
             
        //Optional<String> checkNull= Optional.
    
        if (checkNull.isPresent()) {
            String word = words[5].toLowerCase();
            System.out.print(word);
        }
        else
            System.out.println("word is null");

	}

}
