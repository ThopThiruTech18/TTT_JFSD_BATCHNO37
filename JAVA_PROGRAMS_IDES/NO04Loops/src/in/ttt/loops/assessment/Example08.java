package in.ttt.loops.assessment;

import java.util.Scanner;

public class Example08 {
//	5. Find the sum of the first N natural numbers.
//
//	   sum of n natural numbers = n(n+1)/2

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the table-number :");

		int n = sc.nextInt();

		for (int i = 1; i <= 20; i++) {

			System.out.println(n + "X" + i + "=" + (n * i));

		}

	}

}
