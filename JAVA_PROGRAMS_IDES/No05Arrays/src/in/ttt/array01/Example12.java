package in.ttt.array01;

public class Example12 {
//	5] WAJP to print only unique values in the array.[5,1,4,7,10,1,4]
//            0 1 2 3 4  5 6
	public static void main(String[] args) {
		
		int[] nums= {5,1,4,7,10,1,4,5};
		
		for (int i = 0; i < nums.length; i++) {
			
			boolean isUnique=true;
			for (int j = 0; j < nums.length; j++) {
				
				if(i != j && nums[i] == nums[j])
				{
					isUnique=false;
				}
				
			}
			
			
			if(isUnique==true)
			{
				System.out.println(nums[i]);
				System.exit(0);
			}
		}

		

	}

}
