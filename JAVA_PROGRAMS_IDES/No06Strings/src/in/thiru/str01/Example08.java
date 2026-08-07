package in.thiru.str01;

public class Example08 {

	public static void main(String[] args) {
		String name = "RAdar68";
		char[] x = name.toCharArray();
		int vowelCount = 0;
		int consonetnsCount = 0;
		int numberCount=0;

		for (char c : x) {

			if (c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z') {
				if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' || c == 'A' || c == 'E' || c == 'I'
						|| c == 'O' || c == 'U') {
					
				} else {
					consonetnsCount++;
				}
			}
			
		}
		System.out.println(vowelCount);
		System.out.println(consonetnsCount);
		System.out.println(numberCount);

	}

}
