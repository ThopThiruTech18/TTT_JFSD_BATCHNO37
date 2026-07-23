package in.ttt.loops.assessment;

import java.util.Scanner;

//13. Check whether a number is a Prime number.
//
//--> rule (div by 1 and itself)
//--> 11(1,11)
//--> 17(1,17)
public class Example17 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the input :");

		int n = sc.nextInt();
		
		int primeCount=0;
		
		
		for (int j = 1; j <=n; j++) {
			
			int count = 0;

			for (int i = 1; i <= j; i++) {

				if (j % i == 0) {
					count++; //1
				}

			}

			if (count == 2) {
				primeCount++;
				System.out.println(primeCount+" : "+j);
			}
			
		}

		

		

	}

}
