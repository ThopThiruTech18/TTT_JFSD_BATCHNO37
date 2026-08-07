package in.thiru.str01;

import java.util.Arrays;

public class Example14 {

	public static void main(String[] args) {

		String str1 = "Listen"; //eilnst
		String str2 = "Silent"; //eilnst
		
		str1=str1.toLowerCase();
		str2=str2.toLowerCase();
		
		
		char[] charArray1 = str1.toCharArray();
		char[] charArray2 = str2.toCharArray();
		
		Arrays.sort(charArray1);
		Arrays.sort(charArray2);
		
		System.out.println();
		if(Arrays.equals(charArray1, charArray2))
		{
			System.out.println("Anagram");
		}
		else
		{
			System.out.println("Not An Anagram");
		}
		
		
		

	}

}
