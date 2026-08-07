package in.thiru.str01;

public class Example09 {

	public static void main(String[] args) {

//		14. Write a program to count the number of words in a sentence.
//		--> hi how are you
		String sentence0 = "hi how are you";

		String[] words = sentence0.split(" ");

		int count = 0;

		for (String word : words) {

			count++;

		}
		System.out.println("no of words in the given sentence is : "+count);

	}

}
