package in.ttt.loops.assessment;

import java.util.Scanner;

public class Example12 {
//	5. Find the sum of the first N natural numbers.
//
//	   sum of n natural numbers = n(n+1)/2

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the input :");

		int n = sc.nextInt();

		int sum = 0; // 12345

		while (n > 0) {
			int rem = n % 10;
			sum = sum + rem;
			n = n / 10;
		}

		System.out.println(sum);

	}

}
