package in.ttt.array01;

import java.util.Arrays;

public class Example17 {
//	11] WAJP to find the frequency of each element in the array. 
	// [10,30,15,36,10,30,30] -->[10-2,30-3,15-1,36-1]
	public static void main(String[] args) {

		int[] array = { 10, 30, 15, 36, 10, 30, 30 };
		              //0    1   2   3   4   5   6

		boolean[] isVisited = new boolean[array.length];

		for (int i = 0; i < array.length; i++) {

			if (isVisited[i])
			{
				continue;
			}

			int count = 1;

			for (int j = i + 1; j < array.length; j++) {

				if (array[i] == array[j]) {
					count++;
					isVisited[j] = true;
				}

			}

			System.out.println(array[i] + " : " + count);

		}

	}

}
