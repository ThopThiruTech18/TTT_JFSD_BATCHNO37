package package02;

//Reverse String
public class Practice2 {

	public static void main(String[] args) {
//		 String str = "HelloEW";
//
//	        char[] ch = str.toCharArray();
//
//	        int start = 0;
//	        int end = ch.length - 1;
//
//	        while (start < end) {
//
//	            char temp = ch[start];
//	            ch[start] = ch[end];
//	            ch[end] = temp;
//
//	            start++;
//	            end--;
//	        }
//
//	        System.out.println(new String(ch));

		String name = "Thirumala";

		int start = 0;
		int end = name.length() - 1;

		char[] ch = name.toCharArray();

		while (start < end) {
			char temp = ch[start];
			ch[start] = ch[end];
			ch[end] = temp;

			start++;
			end--;
		}
		
		System.out.println("Reverse string is : "+new  String(ch));

	}

}
