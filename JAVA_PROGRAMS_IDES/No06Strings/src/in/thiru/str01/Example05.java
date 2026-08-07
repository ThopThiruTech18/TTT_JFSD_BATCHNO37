package in.thiru.str01;

public class Example05 {
	
	public static void main(String[] args) {
//		String name = "vinay";
//		
//	  StringBuilder reverse = new StringBuilder(name).reverse();
//	  System.out.println(reverse);
	  
	  
	  String name1="Thiru";
	  name1.concat(" Tech");
	  
	  System.out.println(name1);
	  
	  
	  String name2="Hello ";
	  StringBuffer bfr=new StringBuffer(name2);
	  bfr.append(" India");
	  
	  System.out.println(bfr);
	  
	  
	  String name3="Welcome to ";
	  StringBuffer builder=new StringBuffer(name3);
	  builder.append(" India");
	  System.out.println(builder);
	  
	}

}
