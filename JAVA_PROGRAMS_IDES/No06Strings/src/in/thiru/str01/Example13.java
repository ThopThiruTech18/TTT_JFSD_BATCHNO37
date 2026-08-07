package in.thiru.str01;

public class Example13 {

	public static void main(String[] args) {

//		14. Write a program to count the number of words in a sentence.
//		--> hi how are you
		String name = "apple";
		char[] x = name.toCharArray();

		for (int i = 0; i < name.length(); i++) {

			boolean isUnique = true;

			for (int j = 0; j < name.length(); j++) {

				if (i != j && x[i] == x[j]) {
					isUnique = false;
				}

			}
			
			if(isUnique==true)
			{
				System.out.println(name.charAt(i));
			}

		}

	}

}
