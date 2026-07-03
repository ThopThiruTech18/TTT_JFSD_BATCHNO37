package in.thiru.ternaryoperator;

public class TernaryOperator {

//	Ternery Operator or conditional operator:
//		-----------------------------------------
//
//		(condition)?first_result:second_result

	public static void main(String[] args) {

//		int age = 19;
//		boolean isPersonEligible1 = (age >= 18) ? true : false;
//		System.out.println(isPersonEligible1);
//
//		String isPersonEligible2 = (age >= 18) ? "Person is eligible for the voting"
//				: "Person is not-eligible for the voting";
//
//		System.out.println(isPersonEligible2);
//
//		double isPersonEligible4 = (age >= 18) ? 1.0 : 0.0;
//		System.out.println(isPersonEligible4);
//
//		char isPersonEligible3 = (age >= 18) ? 'E' : 'N';
//		System.out.println(isPersonEligible3);
//		
//		
//		int score = 79;
//		String grade = (score >= 90) ? 
//				"A" :(score >= 80) ? 
//						"B" : "C"; // Assigns "C"
//		
//		System.out.println(grade);

//		int a = 10;
//		int b = 20;
//		int c = 30;
//
//		int largest = (a > b) ? ((a > c) ? a : c): ((b > c) ? b : c);
//
//		System.out.println(largest);

		char ch = 'u';

		String isUpper = (ch >= 'A' && ch <= 'Z') ? "UPPER_CASE" : "LOWERCASE";

		System.out.println(isUpper);

	}

}
