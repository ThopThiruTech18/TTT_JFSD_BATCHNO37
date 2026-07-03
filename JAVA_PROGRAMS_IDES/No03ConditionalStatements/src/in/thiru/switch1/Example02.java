package in.thiru.switch1;

import java.util.Scanner;

public class Example02 {
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		
		//+hari
		//01234
		 System.out.println("Enter the Arithematic Operator :");
		 String next = sc.next();
		 char operator = next.charAt(0);
		
		int a = 10;
		int b = 30;
		switch(operator)
		{
		case '+': System.out.println(a+b); break;
		case '-':System.out.println(a-b);break;
		case '*':System.out.println(a*b);break;
		case '/':System.out.println(a/b);break;
		case '%':System.out.println(a%b);break;
		default:System.out.println("Please enter the valid operator");
		
		}
		
	}

}
