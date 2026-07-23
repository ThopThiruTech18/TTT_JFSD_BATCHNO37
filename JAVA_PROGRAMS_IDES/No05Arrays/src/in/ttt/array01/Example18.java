package in.ttt.array01;

import java.util.Scanner;
//13] WAJP to check whether a specific element is present in the array.
//
//[10, 30, 15, 36, 10, 30, 30]  10

public class Example18 {

	public static void main(String[] args) {

		int[] array = { 10, 30, 15, 36, 20, 44, 100 };

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : "); //100

		int num = sc.nextInt();

		boolean isPresent = false;

		for (int i : array) {

			if (num == i) {
				isPresent = true;
			}

		}
		
		if(isPresent==true)
		{
			System.out.println("Number is present");
		}
		else
		{
			System.out.println("Number is not present");
		}

	}

}
