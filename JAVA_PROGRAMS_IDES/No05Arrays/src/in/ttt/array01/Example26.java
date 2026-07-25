package in.ttt.array01;

import java.util.HashSet;

public class Example26 {

	public static void main(String[] args) {
		
		  int[] arr = {4,2,1,4,5,2,3,1,4,4,4,4};
		  
		  
		  HashSet<Integer> lset=new HashSet<>();
		  
		  
		  for (Integer num : arr) {
			  
			  lset.add(num);
			
		}
		  
		  System.out.println(lset);
		
		

	}

}
