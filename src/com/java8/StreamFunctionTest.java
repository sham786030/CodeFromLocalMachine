package com.java8;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamFunctionTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        
        //Code to make square of numbers using stream
        List<Integer> squareNumber= numbers.stream().map(n->n*n).collect(Collectors.toList());
		System.out.println("Square of numbers: " + squareNumber);
		
		//Use Stream API to find the length of the longest name in the list.
		 List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Eva");
		 int maxLength = names.stream()
		                     .mapToInt(String::length)
		                     .max()
		                     .orElse(0);
		 System.out.println("Length of the longest name: " + maxLength);
		 
		 //Use Stream API to count the total number of distinct words (case-insensitive) in all the sentences.
		 List<String> sentences = Arrays.asList(
	                "Java Stream API provides a fluent interface for processing sequences of elements.",
	                "It supports functional-style operations on streams of elements, such as map-reduce transformations.",
	                "In this exercise, you need to count the total number of words in all sentences."
	        );
		 
	     		long distinctWordCount = sentences.stream()
	     	            // Split each sentence into words (splitting on non-word characters)
	     	            .flatMap(sentence -> Arrays.stream(sentence.split("\\W+")))
	     	            // Convert to lowercase to ensure case-insensitive comparison
	     	            .map(String::toLowerCase)
	     	            // Filter out empty strings (e.g., if sentence ends with punctuation)
	     	            .filter(word -> !word.isEmpty())
	     	            // Collect only distinct words
	     	            .distinct()
	     	            // Count them
	     	            .count();
		     	System.out.println("Total number of distinct words (case-insensitive): " + distinctWordCount);
		     	
		     	//Java code to remove dulicates char from string.
		     	
		     	String str="aabcccdddee";
		     	//op: abcde
		     	Set<Character> set = new LinkedHashSet<>();
		     	char[] result = str.toCharArray();
		     	for(char c: result) {
		         
		     		set.add(c);
		     			System.out.print(c);	
		     	}
		     	//print set below
		     	System.out.println("Set "+set);
		     	String uniqueChar=set.toString();
		     	//print the unique char
		     	System.out.println("Unique char "+uniqueChar);
		     	
		     	//Java code to find maximum lenth of string from a sentence
		     	//Input: "Java is a programming language"
		     	//Output: 11
		     	String sentence = "Java is a programming language";
		     	String[] words = sentence.split(" ");
  		     	int maxLengthOfString = Arrays.stream(words)
 	                              .mapToInt(String::length)
 	                              .max()
 	                              .orElse(0);//what is meaning of orElse
  		     	 	                          //orElse is used to provide a default value in case the stream is empty.
		     	System.out.println("Maximum length of string from a sentence: " + maxLengthOfString);
		     	
		     	Optional<String> lenth=Arrays.stream(words).max(Comparator.comparingInt(String::length));
		     	System.out.println("Maximum length of string from a sentence: " + lenth);
		     	
		     	
		     	//Calculate the average age of a list of Person objects using Java streams
		     	List<Person> people = Arrays.asList(
		     	        new Person("Alice", 30),
		     	        new Person("Bob", 25),
		     	        new Person("Charlie", 35)
		     	    );
		     		
		     	double averageAge = people.stream()
		     	        .mapToInt(Person::getAge)
		     	        .average()
		     	        .orElse(0.0);
		     	System.out.println("Average age of people: " + averageAge);
		     	//why 0.0 is returning the variable "averageAge"
		     	
		     	//Merge two sorted lists into a single sorted list using Java streams:
		     	List<Integer> list1 = Arrays.asList(1, 3, 5, 7);
		     	List<Integer> list2 = Arrays.asList(2, 4, 6, 8);
		     	List<Integer> sortedList=Stream.concat(list1.stream(), list2.stream())
		     	.sorted()
		     	.collect(Collectors.toList());
		     	System.out.println("Sorted List: " + sortedList);
		     	
		     	//Find the intersection of two lists using Java streams:
		     	List<String> listA = Arrays.asList("apple", "banana", "cherry");
		     	List<String> listB = Arrays.asList("banana", "cherry", "date");
		     	List<String> comoonString=listA.stream().filter(listB::contains)
		     	.collect(Collectors.toList());
		     	System.out.println("Common elements: " + comoonString);
		     	
		     	//Given a list of transactions, find the sum of transaction amounts for each day using Java streams:
		     	List<Transaction> transactions = Arrays.asList(// create th Transaction class
		     			
		     		    new Transaction("2022-01-01", 100),
		     		    new Transaction("2022-01-01", 200),
		     		    new Transaction("2022-01-02", 300),
		     		    new Transaction("2022-01-02", 400),
		     		    new Transaction("2022-01-03", 500)
		     		);
		     	
		     	transactions.stream()
		     	    .collect(Collectors.groupingBy(Transaction::getDate, Collectors.summingDouble(Transaction::getAmount)))
		     	    .forEach((date, totalAmount) -> System.out.println("Date: " + date + ", Total Amount: " + totalAmount));

		     	//Find the kth smallest element in an array using Java streams:
		     	int[] arr = {7, 2, 5, 1, 9, 3};
		     	int k = 3; // Find the 3rd smallest element
		     	int kthSmallest = Arrays.stream(arr)
		     	    .distinct() // Remove duplicates
		     	    .sorted()
		     	    .skip(k - 1) // Skip the first k-1 elements
		     	    .findFirst()
		     	    .orElse(-1); // Default value if not found
		     	System.out.println("The " + k + "th smallest element is: " + kthSmallest);
		        
		     	//Given a list of strings, find the frequency of each word using Java streams:
		     	List<String> wordList = Arrays.asList("apple", "banana", "apple", "orange", "banana", "apple");
		     	Map<String, Long> wordFrequency = wordList.stream()
		     	    .collect(Collectors.groupingBy(word -> word, Collectors.counting()));
		     	System.out.println("Word Frequency: " + wordFrequency);
		     	
		     	//Implement a method to partition a list into two groups based on a predicate using Java streams:
		     	List<Integer> numbersList = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
		     	Map<Boolean, List<Integer>> partitioned = numbersList.stream()
		     	    .collect(Collectors.partitioningBy(n -> n % 2 == 0));
		     	System.out.println("Partitioned List: " + partitioned);
		     	
		     	//Java code to get first non repeated character from a string
		     	//for eg: String str="character"
		     			//output:h
		     	String str1="character";
		     	//output:h
		     	Stream<Character> stream = str1.chars().mapToObj(c -> (char) c);
		     	Character firstNonRepeated = stream
		     	    .filter(c -> str1.indexOf(c) == str1.lastIndexOf(c))
		     	    .findFirst()
		     	    .orElse(null);		
                HashMap<Integer,String> map = new HashMap<>();
		     	
		     	
	}

}
