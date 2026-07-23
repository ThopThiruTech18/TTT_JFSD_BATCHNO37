package in.ttt.array01;

import java.util.Arrays;

public class Example14 {
//	8] WAJP to print the numbers in ascending order.
	public static void main(String[] args) {

		int[] nums = { 5, 1, 4, 7, 10, 1, 4 };

		Arrays.sort(nums);

//		for (int i = 0; i < nums.length; i++) {
//			System.out.println(nums[i]);
//		}
		
		System.out.println(Arrays.toString(nums));
		System.out.println("----------------");
		
		for (int i = nums.length-1; i >=0 ; i--) {
			System.out.println(nums[i]);
		}

	}

}
