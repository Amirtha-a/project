package com.Practice;
import java.util.Scanner;
public class Array1 {
	
	public static void main(String[] args) {
		// Question 1:
		{
		        String str1 = "GreensTechnology";
		        String str2 = "Selenium Automation tool";
		        String str3 = "velmurugan";
		        String str4 = "javaprogram";
		        String str5 = "9095484678";
System.out.println("Question-------1");
		        System.out.println("Length of String 1: " + str1.length());
		        System.out.println("Length of String 2: " + str2.length());
		        System.out.println("Length of String 3: " + str3.length());
		        System.out.println("Length of String 4: " + str4.length());
		        System.out.println("Length of String 5: " + str5.length());
		}      
	// Question 2:
		{
		String val1= "GreensTechnology";
		String val2="SeleniumAutomationtool";
		String val3="Velmurugan";
		String val4="j a v a p r o g r a m";
		String val5="9095484678";
		System.out.println("\nQuestion---------2");
		System.out.println("Last index of o:"+val1.lastIndexOf('o'));
		System.out.println("Index of o:"+val2.indexOf('o'));
		System.out.println("Index of n:"+val3.indexOf('n'));
		System.out.println("Last Index of (emptyspace):"+val4.lastIndexOf(' '));
		System.out.println("index of 8:"+val5.indexOf('8'));
		}
		//  Question 3:
		{
			
			String i1= "GreensTechnology";	
			String i2= "SeleniumAutomationtool";
			String i3= "velmurugan";//9,20,5,12,8
			String i4= "j a v a p r o g r a m";
			String i5= "9095484678";
			System.out.println("\nQuestion---------3");
			System.out.println("The Character of h:"+i1.charAt(9));
			System.out.println("The Character of o:"+i2.charAt(20));
			System.out.println("The Character of u:"+i3.charAt(5));
			System.out.println("The Character of p:"+i4.charAt(12));
			System.out.println("The Character of 7:"+i5.charAt(8));
			
		}
		//Question 4:
		{
			Scanner sc=new Scanner(System.in);
			
			System.out.println("\nQuestion--------4");
		System.out.println("Enter the String 1:");
		String r1=sc.nextLine();
		   
		   System.out.println("Enter the string 2:");
		   String r2=sc.nextLine();
		   System.out.println("'Case sensitive'");
		   if(r1.equals(r2)) {
			   System.out.println("'Case sensitive'");
			   System.out.println("Equal");
		   }else {
			   System.out.println("NotEqual");
		   }
		   System.out.println("'Case insensetive'");
		   if(r1.equalsIgnoreCase(r2)) {
			  
			   System.out.println("Equal");
		   }else {
			   System.out.println("NotEqual");
		   }
		   //Question 5
		   {
			System.out.println("Enter the Email:"); 
			String email=sc.nextLine();
			 if (email.contains("@")) {
				 System.out.println("Valid Email");
			 }else
				 System.out.println("Not Valid Email");
		   }
		   
		   
		  sc.close();
		}
	
	}

}





