package in.ttt.array01;

import java.util.Arrays;

public class Example15 {
//	8] WAJP to print the numbers in ascending order.
	public static void main(String[] args) {

		int[] nums = { 5, 1, 4, 7, 10, 1, 4 };
		
		int temp;
		for (int i = 0; i < nums.length; i++) {
			
			for (int j = 0; j < nums.length; j++) {
				
				if(nums[i] > nums[j])
				{
					temp=nums[i];
					nums[i]=nums[j];
					nums[j]=temp;
				}
				
			}
			
		}
		
		System.out.println(Arrays.toString(nums));
		
		
		
		
		
		

		

	}

}
