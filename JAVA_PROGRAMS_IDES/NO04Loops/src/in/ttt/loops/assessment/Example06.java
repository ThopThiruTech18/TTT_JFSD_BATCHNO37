package in.ttt.loops.assessment;

import java.util.Scanner;

public class Example06 {
//	5. Find the sum of the first N natural numbers.
//
//	   sum of n natural numbers = n(n+1)/2

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the n-value :");
		
		int n = sc.nextInt();
		
		int sum =0;
		
		for (int i = 1; i <= n; i++) {
			
			sum=sum+i;
		}
		
		System.out.println(sum);
		
		
		
		

		
		

	}

}
