package in.thiru.switch1;

import java.util.Scanner;

public class Example06 {
	
	public static void main(String[] args) {
		String username ="admin";
		String password ="admin1234";

		if(username.equals("admin"))
		  {
		   System.out.println("Valid username");
		           if(password.equals("admin123"))
		           {
						System.out.println("Login Successful");
		           }
		           else
		           {
		           System.out.println("Login Failed");
		           }
		  }
		  else
		  {
		   System.out.println("Invalid username");
		  }
	}

}
