package in.ttt.loops.patterns.triangle;

public class Example03 {
	
	public static void main(String[] args) {
		
		System.out.println("Started");
		
		for (char i = 'a'; i <='e'; i++) {
			
			
			for (char j = 'a'; j <=i; j++) {
				
				System.out.print(j);
				
			}
			System.out.println();
			
		}
		
		System.out.println("Ended");
		
	}

}
