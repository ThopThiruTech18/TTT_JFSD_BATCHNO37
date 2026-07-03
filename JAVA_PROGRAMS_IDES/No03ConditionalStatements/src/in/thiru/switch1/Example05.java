package in.thiru.switch1;

import java.util.Scanner;

public class Example05 {
	
	public static void main(String[] args) {
		//ClassName name=new ClassName();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your marks : (0 to 100)");
		int marks = sc.nextInt();
		
		if(marks <= 100 && marks >= 90) //90,91,92....100
		{
		 System.out.println("A-GRADE");	
		}
		else if(marks <= 89 && marks >= 75)
		{
			System.out.println("B-GRADE");
		}
		else if(marks <= 74 && marks >= 50)
		{
			System.out.println("C-GRADE");
		}
		else if(marks <= 49 && marks >= 35)
		{
			System.out.println("D-GRADE");
		}
		else if(marks < 35)
		{
			System.out.println("FAIL");
		}
		else
		{
			System.out.println("Please enter the valid marks");
		}
		
		
		
		
		
	}

}
