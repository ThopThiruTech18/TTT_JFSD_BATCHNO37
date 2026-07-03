package in.ttt.loops.assessment;

import java.util.Scanner;

public class Example13 {
//	11. Check whether a number is a Palindrome.
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the input :");

		int n = sc.nextInt();
		int temp=n;
		
		int rev = 0; //4567
		
		while(n > 0)     
		{
			  int rem=n%10;  
			  rev = rev * 10 +rem; //0+7=rev-->7-->70+6=76--> 760+5->7650+4
			  n=n/10;
		} 
		
		if(temp == rev)
		{
			System.out.println("Polindrome number");
		}else
		{
			System.out.println("Not a polindrome Number");
		}

		

	}

}
