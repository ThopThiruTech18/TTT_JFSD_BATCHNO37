package in.thiru.str01;

public class Example04 {
	
	public static void main(String[] args) {
		String name = "vinay";
		
	    char[] charArray = name.toCharArray();
	    
	    for (int i = charArray.length-1; i >= 0; i--) {
			System.out.println(charArray[i]);
		}
	    
	    
	    
	    System.out.println("--------------");
	    
	    int start=name.length()-1;
	    while(start >= 0 )
	    {
	    
	    	System.out.println(charArray[start]);
	    	start--;
	    }
	}

}
