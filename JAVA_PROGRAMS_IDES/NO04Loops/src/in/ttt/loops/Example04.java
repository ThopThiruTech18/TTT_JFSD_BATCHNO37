package in.ttt.loops;

public class Example04 {

	public static void main(String[] args) {

		System.out.println("for loop");
		int start2 = 1;
		int end2 = 10;

		for (int i = start2; i <= end2; i++) {
			System.out.println(i);

		}

		System.out.println("while loop");
		int start1 = 1;
		int end1 = 10;

		while (start1 <= end1) {
			System.out.println(start1);
			start1++;
		}

		System.out.println("do-while loop");
		int start = 1;
		int end = 10;

		do {
			System.out.println(start);
			start++;
		} while (start <= end);

	}

}
