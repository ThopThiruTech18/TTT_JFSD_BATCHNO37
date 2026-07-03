package in.ttt.loops;
//WAJP print the odd numbers from 100 to 1
public class Example09 {

	public static void main(String[] args) {

		System.out.println("for loop");
		int start2 = 99;
		int end2 = 1;

		for (int i = start2; i >= end2; i-=2) {
			System.out.println(i);

		}

		System.out.println("while loop");
		int start1 = 99;
		int end1 = 1;

		while (start1 >= end1) {
			System.out.println(start1);
			start1-=2;
		}

		System.out.println("do-while loop");
		int start = 99;
		int end = 1;

		do {
			System.out.println(start);
			start-=2;
		} while (start >= end);

	}

}
