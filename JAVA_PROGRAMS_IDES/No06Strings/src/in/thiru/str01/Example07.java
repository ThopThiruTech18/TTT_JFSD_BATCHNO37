package in.thiru.str01;

public class Example07 {
	
	public static void main(String[] args) {
		String name = "Radar";
		
		String sum="";
		for (int i = name.length()-1; i >= 0; i--) {
			sum=sum+name.charAt(i);
		}
		System.out.println();
		if(name.equalsIgnoreCase(sum))
		{
			System.out.println("Polindrom");
		}
		else
		{
			System.out.println("Not a polindrom");
		}
		
	  
	  
	  
	  
	  
	}

}
