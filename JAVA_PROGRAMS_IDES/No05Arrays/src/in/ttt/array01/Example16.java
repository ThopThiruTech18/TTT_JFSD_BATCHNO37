package in.ttt.array01;

import java.util.Arrays;

public class Example16 {
//	10] WAJP to reverse the array elements. [5, 1, 4, 7, 10, 1, 4] --> [4,1,10,7,4,1,5]
	public static void main(String[] args) {

		int[] nums = { 5, 1, 4, 7, 10, 1, 4 };
		// 0 1 2 3 4 5 6

		for (int i = nums.length - 1; i >= 0; i--) {
			System.out.println(nums[i]);
		}

	}

}
