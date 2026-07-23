package in.ttt.loops.assessment;

import java.util.Scanner;

public class Example12 {
//	5. Find the sum of the first N natural numbers.
//
//	   sum of n natural numbers = n(n+1)/2

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the input :");

		int n = sc.nextInt();  //12345

		int sum = 0; 			//12345,1234,123,12,1

		while (n > 0) {
			int rem = n % 10;  //5,4,3,2
			sum = sum + rem;//0+5=5(sum) -->5+4(9)=>9+3=12(sum)=>12+2=14(sum)+1=15
			n = n / 10;//1234,123,12,1,0
		}

		System.out.println(sum);

	}

}
