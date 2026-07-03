package in.ttt.loops;
//WAJP Print the even numbers from 1 to 100
public class Example07 {

	public static void main(String[] args) {

		System.out.println("for loop");
		int start2 = 100;
		int end2 = 0;

		for (int i = start2; i >= end2; i-=2) {
			System.out.println(i);

		}

		System.out.println("while loop");
		int start1 = 100;
		int end1 = 0;

		while (start1 >= end1) {
			System.out.println(start1);
			start1-=2;
		}

		System.out.println("do-while loop");
		int start = 100;
		int end = 0;

		do {
			System.out.println(start);
			start-=2;
		} while (start >= end);

	}

}
