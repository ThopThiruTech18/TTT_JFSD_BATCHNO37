package in.ttt.array01;

import java.util.Iterator;

public class Example09 {
//	3] WAJP to get the minimum value in the array.
	public static void main(String[] args) {

		int[] numbers = { 1000, 20, 30, 40, 100, 2, 21, 2, 2, 2, 2 };

		int firstMin = numbers[0];
		int secondMin = numbers[0];

		
            for (int i = 0; i < numbers.length; i++) {
            	
            	
            	if (firstMin > numbers[i]) {
    				secondMin = firstMin;
    				firstMin = numbers[i];
    			} else if (secondMin > numbers[i] && numbers[i] != firstMin) {
    				secondMin = numbers[i];
    			}
				
			}
			

		
		
		System.out.println(firstMin);
		System.out.println(secondMin);

	}

}
