package in.ttt.loops.assessment;

import java.util.Scanner;

public class Example10 {
//	8. Reverse a given number.
//	sum = sum*10 + rem;
//
//4567 --> 7654

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the input :");

		int n = sc.nextInt();
		
		int rev = 0; //0
		
		while(n > 0)     
		{
			  int rem=n%10;  
			  rev = rev * 10 +rem; //0+7=rev-->7-->70+6=76--> 760+5->7650+4=7654
			  n=n/10;
		} 
		
		System.out.println(rev);

		

	}

}
