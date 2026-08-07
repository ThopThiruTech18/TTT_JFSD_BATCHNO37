package in.thiru.str01;

public class Example03 {
	
	public static void main(String[] args) {
		String name = "vinay";
		
	    char[] charArray = name.toCharArray();
	    
	    for (int i = 0; i < charArray.length; i++) {
			System.out.println(charArray[i]);
		}
	    
	    
	    System.out.println("--------------");
	    for (char c : charArray) {
	    	
	    	System.out.println(c);
			
		}
	    
	    System.out.println("--------------");
	    
	    int start=0;
	    while(start <= name.length()-1)
	    {
	    
	    	System.out.println(charArray[start]);
	    	start++;
	    }
	}

}
