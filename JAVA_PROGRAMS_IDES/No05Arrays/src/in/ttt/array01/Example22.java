package in.ttt.array01;

public class Example22 {

	public static void main(String[] args) {

		int[] array1 = { 1, 2, 3, 4 };
		int[] array2 = { 3, 4, 5, 6 };

		for (int num1 : array1) {

			for (int num2 : array2) {

				if (num1 == num2) {
					System.out.println(num1);
				}

			}

		}

	}

}
