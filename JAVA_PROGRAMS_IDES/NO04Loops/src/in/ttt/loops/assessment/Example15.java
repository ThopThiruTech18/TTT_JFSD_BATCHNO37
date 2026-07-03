package in.ttt.loops.assessment;

import java.util.Scanner;

//12. Check whether a number is an Armstrong number.
//
//3 -> 3 pow1
//12 -> 1 power 2 + 2 power 2
//123 -> 1 power 3 + 2 power 3 +   3 power 3
public class Example15 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the input :");

		int n = sc.nextInt();
		int sum = 0;

		int temp = n;
		

		int length = String.valueOf(n).length();
		

		while (n > 0) {
			int rem = n % 10;
			sum = sum + (int)Math.pow(rem, length);  
			n = n / 10;
		}

		if (temp == sum) {
			System.out.println("Given number is armstrong number");
		} else {
			System.out.println("Not an armstrong number");
		}

	}

}
