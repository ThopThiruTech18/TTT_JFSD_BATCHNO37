package in.ttt.loops.assessment;

import java.util.Scanner;

//15. Generate the Fibonacci series up to N terms.
//
//0,1,1,2,3,5,8,13,21,34,.....


public class Example18 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the input :");

		int n = sc.nextInt();
		
		int first=0;
		int second=1;
		
		for (int i = 1; i <= n; i++) {  //0,1,1,2,3
			
			System.out.println(first);
			
			int third=first+second; //0+1=1(third),1+1=2(third),1+2=3,2+3=5
			first=second;//3
			second=third;//5
			
		}
		
		
		
		
		
			

		

		

	}

}
