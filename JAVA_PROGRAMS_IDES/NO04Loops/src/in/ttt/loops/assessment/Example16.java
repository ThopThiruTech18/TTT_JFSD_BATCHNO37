package in.ttt.loops.assessment;

import java.util.Scanner;

//13. Check whether a number is a Prime number.
//
//--> rule (div by 1 and itself)
//--> 11(1,11)
//--> 17(1,17)
public class Example16 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the input :");

		int n = sc.nextInt();

		int count = 0;
//19
		for (int i = 1; i <= n; i++) {

			if (n % i == 0) {
				count++; //1
			}

		}

		if (count == 2) {
			System.out.println("Prime Number");
		} else {
			System.out.println("Not a Prime Number");
		}

	}

}
