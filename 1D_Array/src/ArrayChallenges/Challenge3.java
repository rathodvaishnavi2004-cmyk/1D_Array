//Problem Statement :
//You are given an array of integers.
 //Write a Java program to count how many elements are greater than the first element of the array.

package ArrayChallenges;

import java.util.Arrays;
import java.util.Scanner;

public class Challenge3 {
	public static void main(String[] args) {
        Scanner read = new Scanner(System.in);

        // Input
        int n = read.nextInt();

        int[] arr = new int[n];

        
        for (int i = 0; i < n; i++) {
            arr[i] = read.nextInt();
        }

        // Adding first element
        int firstElement = arr[0];

        // Sort the array
        Arrays.sort(arr);

        // Count elements greater than the first element
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] > firstElement) {
                count++;
            }
        }

        // Output
        System.out.println(count);

        read.close();
    }

}
