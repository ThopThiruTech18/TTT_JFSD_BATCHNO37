package in.ttt.array01;

import java.util.Scanner;
//14] WAJP to count even and odd numbers in the array.

public class Example20 {

	public static void main(String[] args) {

		int[] array = { 10, 30, 15, 36, 20, 44, 11, 13 };

		
		
		System.out.println("Even numbers are : ");
		for (int i : array) {

			if (i % 2 == 0)
				System.out.println(i);

		}
		System.out.println("Odd numbers are : ");
		for (int i : array) {

//			if (i % 2 == 1)
//				System.out.println(i);
			
			if (i % 2 != 0)
				System.out.println(i);


		}

	}

}
