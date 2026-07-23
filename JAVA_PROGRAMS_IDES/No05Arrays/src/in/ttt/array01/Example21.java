package in.ttt.array01;

import java.util.Arrays;
//14] WAJP to count even and odd numbers in the array.

public class Example21 {

	public static void main(String[] args) {

		int[] array1 = { 1, 2, 3, 4, 5, 6 };
		int[] array2 = { 11, 12, 13, 14, 15, 16 };

		int[] combinedBucket = new int[array1.length + array2.length];// 12 --> 0's

		int startIndex = 0;
		for (int i : array1) {
			combinedBucket[startIndex] = i;
			startIndex++;
		}

		for (int i : array2) {
			combinedBucket[startIndex] = i;
			startIndex++;
		}

		System.out.println(Arrays.toString(combinedBucket));

	}

}
