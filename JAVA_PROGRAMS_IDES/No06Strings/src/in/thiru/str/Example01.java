package in.thiru.str;

public class Example01 {
	
	
	public static void main(String[] args) {
		
		
		String name1 = "vijay";
		String name2 = "vijay";
		String name4 = "vijay";
		String name3 = "tharun";


		String n1 = new String("vijay");
		String n2 = new String("vijay");
		String n3 = new String("varun");
		String n4 = new String("ramu");
		String n5 = new String("charan");
		
		
		
		
		
		//== operator
		System.out.println(name1 == name2);//true
		System.out.println(name1 == n1);  //false
		
		System.out.println(n1 == n2);//false
		System.out.println(n1 == n3);  //false
		System.out.println(n4 == n5);//false
		System.out.println(name2 == name4);  //true
		
		
		
		
		
		//equals() methdo
//		System.out.println(name1.equals(n1)); //false
//		System.out.println(name1.equals(name2)); //false
//		System.out.println(name1.equals(n3)); //false
//		System.out.println(name1.equals(name3)); //false
		
		
		
		
	}

}
