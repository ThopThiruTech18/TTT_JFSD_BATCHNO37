package in.ttt.loops.assessment;

import java.util.Scanner;

public class Example10 {
//	5. Find the sum of the first N natural numbers.
//
//	   sum of n natural numbers = n(n+1)/2

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the input :");

		int n = sc.nextInt();
		
		int rev = 0; //4567
		
		while(n > 0)     
		{
			  int rem=n%10;  
			  rev = rev * 10 +rem; //0+7=rev-->7-->70+6=76--> 760+5->7650+4
			  n=n/10;
		} 
		
		System.out.println(rev);

		

	}

}
