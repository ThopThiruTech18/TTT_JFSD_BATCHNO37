package package02;

//Reverse String
public class Practice5 {

	public static void main(String[] args) {
		String str = "madamk";

		for (int i = 0; i < str.length(); i++) {

			boolean isUnique = true;

			for (int j = 0; j < str.length(); j++) {

				if (i != j && str.charAt(i) == str.charAt(j)) {
					isUnique = false;
				}

			}

			if (isUnique) {
				System.out.println(str.charAt(i));
				System.exit(0);
			}

		}

	}

}
