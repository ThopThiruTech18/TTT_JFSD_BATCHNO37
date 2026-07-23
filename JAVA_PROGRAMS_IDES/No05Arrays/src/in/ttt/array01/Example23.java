package in.ttt.array01;

public class Example23 {

	public static void main(String[] args) {

		// 1 to 5
//		0, 1, 0, 2, 4, 5, 0, 10, 33

		// 1,2,4,5,10,33,0,0,0
		// 0,1,2,3,4,5,6,7,8

		int[] array = { 0, 1, 0, 2, 4, 5, 0, 10, 33 };
		int[] newArray = new int[array.length];

		int index = 0;

		for (int i : array) {

			if (i != 0) {
				newArray[index++] = i;
			}

		}

		for (int i : array) {

			if (i == 0) {
				newArray[index++] = i;
			}

		}

	}

}
