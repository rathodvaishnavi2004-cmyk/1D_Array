//Problem Statement
//Given an array of integers, check whether all elements are unique.
//If any element repeats, print NO, otherwise print YES.

package ArrayChallenges;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Challenge2 {
	@SuppressWarnings("resource")
	public static void main(String[] args) {
        Scanner read = new Scanner(System.in);

        //Input
        int n = read.nextInt();
        int[] arr = new int[n];

        Set<Integer> set = new HashSet<>();

        //Condition
        for (int i = 0; i < n; i++) {
            arr[i] = read.nextInt();
            if (set.contains(arr[i])) {
        
            	//Output
                System.out.println("NO");
                return;
            }
            set.add(arr[i]);
        }
        System.out.println("YES");
        read.close();
	}
}

