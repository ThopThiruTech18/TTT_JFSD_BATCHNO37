package package02;

//Reverse String
public class Practice6 {

	public static void main(String[] args) {
		 String str = "aaabbccccdd";

	        StringBuilder result = new StringBuilder();

	        int count = 1;

	        for (int i = 0; i < str.length(); i++) {

	            if (i < str.length() - 1 &&
	                    str.charAt(i) == str.charAt(i + 1)) {

	                count++;

	            } else {

	                result.append(str.charAt(i));
	                result.append(count);
	                count = 1;

	            }

	        }

	        System.out.println(result);

	}

}
