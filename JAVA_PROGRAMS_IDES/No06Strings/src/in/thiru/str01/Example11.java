package in.thiru.str01;

public class Example11 {

	public static void main(String[] args) {

//		14. Write a program to count the number of words in a sentence.
//		--> hi how are you
		String sentence0 = "hi how are you";

		String[] words = sentence0.split(" ");

		String totolReverseSum = "";

		for (String word : words) {

			String sum = "";
			
			char[] x = word.toCharArray();

			for (int i = word.length() - 1; i >= 0; i--) {
				sum = sum + x[i];

			}

			totolReverseSum = totolReverseSum + sum + " ";

		}

		System.out.println(totolReverseSum);

	}

}
