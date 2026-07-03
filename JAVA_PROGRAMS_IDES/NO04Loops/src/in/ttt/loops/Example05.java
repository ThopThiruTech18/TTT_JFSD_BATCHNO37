package in.ttt.loops;
//10,9,8,7,6,5,4,3,2,1
public class Example05 {

	public static void main(String[] args) {

		System.out.println("for loop");
		int start2 = 10;
		int end2 = 1;

		for (int i = start2; i >= end2; i--) {
			System.out.println(i);

		}

		System.out.println("while loop");
		int start1 = 10;
		int end1 = 1;

		while (start1 >= end1) {
			System.out.println(start1);
			start1--;
		}

		System.out.println("do-while loop");
		int start = 10;
		int end = 1;

		do {
			System.out.println(start);
			start--;
		} while (start >= end);

	}

}
