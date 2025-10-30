package com.Practice;
import java.util.Scanner;
public class Question {
	public static void main(String[] args) {
		
	
	
	// Question 5.2
	Scanner sc=new Scanner(System.in);
	
	
	System.out.println("Enter your Mobile Number:");
	String no=sc.nextLine();
	boolean isvalid=no.matches("[0-9]+");
	System.out.println(isvalid);
	
	// Question 6
	
	System.out.println("enter the name:");
	String val=sc.nextLine();
	System.out.println("Length of name"+val.length());
	
	
	//Question 7
	
	
	        System.out.print("Enter a string: ");
	        String text = sc.nextLine();

	        char first = text.charAt(0);                    // first char
	        char last = text.charAt(text.length() - 1);     // last char

	        System.out.println("First character: " + first);
	        System.out.println("Last character: " + last);
	    
	

	sc.close();
	}
}