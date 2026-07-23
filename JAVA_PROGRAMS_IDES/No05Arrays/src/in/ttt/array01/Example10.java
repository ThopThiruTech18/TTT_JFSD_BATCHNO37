package in.ttt.array01;

public class Example10 {
//	3] WAJP to get the minimum value in the array.
	public static void main(String[] args) {

		int[] numbers = { 1000, 20, 30, 40, 100, 2, 21, 2, 2, 2, 2 };

//		int firstMax = numbers[0];  //1000
//		int secondMax = numbers[0]; //1000
		
		int firstMax = Integer.MIN_VALUE;
		int secondMax = Integer.MIN_VALUE;

		for (int num : numbers) {  //1000,20

			if (firstMax < num) {  
				secondMax = firstMax;
				firstMax = num;
			} else if (secondMax < num && num != firstMax) {
				secondMax = num;
			}

		}
		//1000
		System.out.println(firstMax);
		System.out.println(secondMax);

	}

}
