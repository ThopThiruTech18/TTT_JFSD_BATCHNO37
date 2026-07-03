package in.thiru.relational;

public class RelationalOperator01 {

	/*
	 * Relational Operators or Comparisonal Operators
	 * ----------------------------------------------- < -> Less than > -> Greater
	 * Than <= -> Less than or equal >= -> greater than or equal == -> equal != ->
	 * not equal
	 * 
	 */

	public static void main(String[] args) {

		int a = 10;
		int b = 30;

		System.out.println(a > b);  //10 > 30  false
		System.out.println(a >= b);//10 >= 30  false
		System.out.println(a < b); //10 < 30  true
		System.out.println(a <= b);//10 <= 30  true
		System.out.println(a == b);//10 == 30  false
		System.out.println(a != b);//10 != 30  true

	}

}
