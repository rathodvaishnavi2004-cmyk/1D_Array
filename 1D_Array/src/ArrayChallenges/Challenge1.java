//Problem Statement :
//You are given an array of integers representing daily profit and loss values.
//Write a Java program to count:

//Number of positive values
//Number of negative values
//Number of zero values

package ArrayChallenges;

import java.util.Scanner;

public class Challenge1 {
	public static void main(String[] args) {
		Scanner read = new Scanner(System.in);
		
		//Input
		System.out.println("Enter The Number Values :");
		int N = read.nextInt();
		
		int Positive = 0;
        int Negative = 0;
        int Zero = 0;
		
		//Condition
        for (int i = 0; i < N; i++) {
            int num = read.nextInt();
            if (num > 0) {
                Positive++;
            } 
            else if (num < 0) {
                Negative++;
            } 
            else {
                Zero++;
            }
        }
         //Output
        System.out.println("Positive: " + Positive);
        System.out.println("Negative: " + Negative);
        System.out.println("Zero: " + Zero);

        read.close();
	}

}

