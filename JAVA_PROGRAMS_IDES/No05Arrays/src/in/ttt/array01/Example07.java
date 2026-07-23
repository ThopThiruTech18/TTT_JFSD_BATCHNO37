package in.ttt.array01;

public class Example07 {
//	4)WAJP to get the maximum value in the array
	public static void main(String[] args) {

		int[] numbers = { 1000, 20, 30, 40, 100, 2, 21,10000 };
		int max = numbers[1];

		for (int num : numbers) {

			if (max < num) {
				max = num;
			}

		}
		
		System.out.println("maximum element is : "+max);

	}

}
