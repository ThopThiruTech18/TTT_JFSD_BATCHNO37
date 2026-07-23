package in.ttt.loops.patterns;

public class Pattern07 {

	public static void main(String[] args) {   //11X5=55
		
		int count=1;

		for (char i = 'a'; i <= 'e'; i++) {     //5

			for (char j = 'a'; j <= 'e'; j++) { //5

				System.out.print(count++);

			}
			System.out.println();

		}
	}

}
