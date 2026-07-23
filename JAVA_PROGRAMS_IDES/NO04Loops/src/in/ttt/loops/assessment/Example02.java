package in.ttt.loops.assessment;

public class Example02 {
//	2. Print numbers from 100 to 1.
	
	public static void main(String[] args) {
		
		int start1 = 100;
		int end1 = 1;
		System.out.println("for while loop");
		for(int i=start1;i>=end1;i--)
		{
		 System.out.println(i);
		}
//
		System.out.println(" while loop");
		
		int start2 = 100;
		int end2 = 1;
		while(start2 >= end2)
		{
		 System.out.println(start2);
		 start2--;
		 }
		System.out.println("Do while loop");
		
		int start3 = 10;
		int end3 = 1;
		do
		{
		 System.out.println(start3);
		 start3--;
		 }
		 while(start3 >= end3);
		
	}

}
