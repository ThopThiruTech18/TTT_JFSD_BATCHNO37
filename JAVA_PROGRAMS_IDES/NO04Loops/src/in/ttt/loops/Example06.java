package in.ttt.loops;
//WAJP Print the even numbers from 1 to 100
public class Example06 {

	public static void main(String[] args) {

		System.out.println("for loop");
		int start2 = 0;
		int end2 = 10;

		for (int i = start2; i <= end2; i+=2) {
			System.out.println(i);

		}

		System.out.println("while loop");
		int start1 = 0;
		int end1 = 10;

		while (start1 <= end1) {
			System.out.println(start1);
			start1+=2;
		}

		System.out.println("do-while loop");
		int start = 0;
		int end = 10;

		do {
			System.out.println(start);
			start+=2;
		} while (start <= end);

	}

}
