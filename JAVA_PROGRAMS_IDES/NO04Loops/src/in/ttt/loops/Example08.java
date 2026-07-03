package in.ttt.loops;
//WAJP print the odd numbers from 1 to 100
public class Example08 {

	public static void main(String[] args) {

		System.out.println("for loop");
		int start2 = 1;
		int end2 = 100;

		for (int i = start2; i <= end2; i+=2) {
			System.out.println(i);

		}

		System.out.println("while loop");
		int start1 = 1;
		int end1 = 100;

		while (start1 <= end1) {
			System.out.println(start1);
			start1+=2;
		}

		System.out.println("do-while loop");
		int start = 1;
		int end = 100;

		do {
			System.out.println(start);
			start+=2;
		} while (start <= end);

	}

}
