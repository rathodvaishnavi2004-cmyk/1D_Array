//Problem Statement
//An array is said to be a palindrome if it reads the same from left to right and right to left.
//Write a Java program to check whether the given array is a palindrome.

package ArrayChallenges;

import java.util.Scanner;

public class Challenge4 {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);

        // Input
        int n = read.nextInt();

        int[] arr = new int[n];
        int[] rev = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = read.nextInt();
            rev[i] = arr[i]; // copy original array
        }

        for (int i = 0; i < n / 2; i++) {
            int temp = rev[i];
            rev[i] = rev[n - 1 - i];
            rev[n - 1 - i] = temp;
        }

        // Check palindrome
        boolean isPalindrome = true;
        for (int i = 0; i < n; i++) {
            if (arr[i] != rev[i]) {
                isPalindrome = false;
                break;
            }
        }

        // Output 
        if (isPalindrome) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }

        read.close();
    }

}

