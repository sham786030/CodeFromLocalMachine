package com.interview;


import java.util.Arrays;

public class CompareTwoArray {

    public static void main(String[] args) {
        int[] array1 = {1, 2, 3, 4, 5};
        int[] array2 = {1, 2, 3, 4, 5};
        
        
        System.out.println("==========="+Arrays.equals(array1, array2));

        if (areArraysEqual(array1, array2)) {
            System.out.println("Both arrays are equal.");
        } else {
            System.out.println("Arrays are not equal.");
        }
        
        int[] array11 = {1, 2, 3, 4, 5};
        int[] array22 = {5, 2, 3, 4, 1};
        //Write java code to sort the array then keep in the int array
        System.out.println("==========="+Arrays.equals(array11, array22));
        Arrays.sort(array11);
        Arrays.sort(array22);
        System.out.println("==========="+Arrays.equals(array11, array22));
        System.out.println("Sorted Array 1: " + Arrays.toString(array11));
        
        
        
    }

    private static boolean areArraysEqual(int[] arr1, int[] arr2) {
        // Check if lengths are equal
        if (arr1.length != arr2.length) {
            return false;
        }

        // Compare contents of arrays
        return Arrays.equals(arr1, arr2);
        
       
    }
}
