package in.ttt.array01;

import java.util.Iterator;

public class Example08 {
//	3] WAJP to get the minimum value in the array.
	public static void main(String[] args) {

		int[] numbers = { 1000, 20, 30, 40, 100, 2, 21, 2, 2, 2, 2 };

//		int firstMin = numbers[0];  //1000,20,2
//		int secondMin = numbers[0]; //1000,30,20
		
		
		int firstMin = Integer.MAX_VALUE;
		int secondMin = Integer.MAX_VALUE;

		for (int num : numbers) {  //1000,20,30,40,100,2

			if (firstMin > num) {  
				secondMin = firstMin;
				firstMin = num;
			} else if (secondMin > num && num != firstMin) {
				secondMin = num;
			}

		}
		//1000
		System.out.println(firstMin);
		System.out.println(secondMin);

	}

}
