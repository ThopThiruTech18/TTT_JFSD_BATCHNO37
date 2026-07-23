package in.ttt.array01;

import java.util.Scanner;
//14] WAJP to count even and odd numbers in the array.

public class Example19 {

	public static void main(String[] args) {

		int[] array = { 10, 30, 15, 36, 20, 44, 11, 13 };
		
		int evenCount=0;
		int oddCount=0;
		
		for (int num : array) {
			
			if(num%2==0)
			{
				evenCount++;
			}
			else
			{
				oddCount++;
			}
			
		}
		

	}

}
