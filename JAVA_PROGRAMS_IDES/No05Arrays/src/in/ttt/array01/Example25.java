package in.ttt.array01;

import java.util.Arrays;

public class Example25 {

	public static void main(String[] args) {
//
//		// 1 to 5
////		0, 1, 0, 2, 4, 5, 0, 10, 33
//
//		// 1,2,4,5,10,33,0,0,0
//		// 0,1,2,3,4,5,6,7,8
//
//		int[] array = { 0, 1, 0, 2, 4, 5, 0, 10, 33 };
//		int[] newArray = new int[array.length];
//
//		int index = array.length-1;
//
//		for (int i = newArray.length-1; i >=0 ; i--) {
//			if (array[i] != 0) {
//				newArray[index--] = array[i];
//			}
//		}
//
//		for (int i = 0; i < newArray.length; i++) {
//
//			if (array[i] == 0) {
//				newArray[index--] = array[i];
//			}
//
//		}
//		
//		System.out.println(Arrays.toString(newArray));

		int arr[] = { 1, 1, 1,2, 2, 3, 4, 4, 5 };

		int j = 0; // 1

		for (int i = 1; i < arr.length; i++) {
			if (arr[j] != arr[i]) {
				j++;
				arr[j] = arr[i];
			}
		}

		System.out.print("After Removing Duplicates: ");

		for (int i = 0; i <= j; i++) {
			System.out.print(arr[i] + " ");
		}

	}

}
