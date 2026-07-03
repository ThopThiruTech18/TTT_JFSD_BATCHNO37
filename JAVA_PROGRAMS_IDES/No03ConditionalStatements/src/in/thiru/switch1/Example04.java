package in.thiru.switch1;

import java.util.Scanner;

public class Example04 {
	
	public static void main(String[] args) {
		//ClassName name=new ClassName();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your age : ");
		int age = sc.nextInt();
		
		if(age >= 18)
		{
		 System.out.println("Person is eligible for the voting");	
		}
		else
		{
			 System.out.println("Person is Not eligible for the voting");	
		}
		
		
		
		
	}

}
