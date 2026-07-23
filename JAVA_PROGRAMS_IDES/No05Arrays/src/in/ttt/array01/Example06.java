package in.ttt.array01;

public class Example06 {
//	3] WAJP to get the minimum value in the array.
	public static void main(String[] args) {

		int[] numbers = { 1000, 20, 30, 40, 100, 2, 21 };
		int min = numbers[0];

		for (int num : numbers) {

			if (min > num) {
				min = num;
			}

		}
		
		System.out.println("Minimum element is : "+min);

	}

}
