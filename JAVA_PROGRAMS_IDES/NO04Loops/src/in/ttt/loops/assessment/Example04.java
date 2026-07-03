package in.ttt.loops.assessment;

public class Example04 {
//	3. Print all even numbers between 1 and 100.->>

	public static void main(String[] args) {

		
		System.out.println("for loop");
		int start = 1;
		int end = 100;

		for (int i = start; i <= end; i++) {

			if (i % 2 != 0) {
				System.out.println(i);
			}

		}
//		
		
		System.out.println("While loop");

		int start1 = 1;
		int end1 = 100;

		while (start1 <= end1) {

			if (start1 % 2 != 0) {
				System.out.println(start1);
			}

			start1++;
		}
		
		System.out.println("Do While loop");
		int start2 = 1;
		int end2 = 100;

		do {

			if (start2 % 2 != 0) {
				System.out.println(start2);
			}

			start2++;
		}
		while (start2 <= end2);

	}

}
