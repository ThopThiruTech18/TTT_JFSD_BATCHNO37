package in.thiru.str;

import java.util.Scanner;

public class Example09 {

	public static void main(String[] args) {
		
		
		//ClassName name =new ClassName();
		Scanner sc=new Scanner(System.in);
//		name
//		age
//		marks
//		isPass
		System.out.println("Enter your  name : ");
		String name = sc.next();
		System.out.println("Enter your  age : ");
		int age = sc.nextInt();
		System.out.println("Enter your  marks : ");
		double marks = sc.nextDouble();
		System.out.println("Is pass all the subject(true/false) : ");
		 boolean isPass = sc.nextBoolean();
		 
		 
		 
		 System.out.println("Your name is : "+name);
		 System.out.println("Your age is : "+age);
		 
		 System.out.println("Your marks is : "+marks);
		 System.out.println("Your result is : "+isPass);
		


	

	}

}
