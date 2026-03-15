package com.interview;

public class FindContineousSequenceNumbersFromStringArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// find the continuous sequence number using stream api
		String inputArr[] = { "1", "2", "3", "5", "9", "a", "6", "7", "8", "4", "@", "-5", "-7", "-3", "-2", "-1" };
		//				output
		//				1 2 3
		//				6 7 8
		//				-3 -2 -1
		int start = 0;
		int end = 0;
		for (int i = 0; i < inputArr.length; i++) {
			try {
				int num = Integer.parseInt(inputArr[i]);
				if (i == 0 || num == Integer.parseInt(inputArr[i - 1]) + 1) {
					end = i;
				} else {
					if (end > start) {
						System.out.println("Continuous sequence: "
								+ String.join(" ", java.util.Arrays.copyOfRange(inputArr, start, end + 1)));
					}
					start = i;
					end = i;
				}
			} catch (NumberFormatException e) {
				if (end > start) {
					System.out.println("Continuous sequence: "
							+ String.join(" ", java.util.Arrays.copyOfRange(inputArr, start, end + 1)));
				}
				start = i + 1;
				end = i + 1;
			}
		}
		if (end > start) {
			System.out.println(
					"Continuous sequence: " + String.join(" ", java.util.Arrays.copyOfRange(inputArr, start, end + 1)));
		}

	}

}
