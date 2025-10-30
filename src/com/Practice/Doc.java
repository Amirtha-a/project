package com.Practice;

import java.util.Scanner;

public class Doc {
	
	public static void main(String[] args) {
		
		double Salary[]= {12000.0,20000.0,25000.0};
		for(int i=0;i<Salary.length;i++) {
			
			System.out.println("emp"+(i+1)+":"+Salary[i]);
			
		}
	
		Scanner sc=new Scanner(System.in);
		String name[]=new String[3];
		for (int i=0;i<name.length;i++) {
			System.out.println("Enter the emp name:");
			name[i]=sc.nextLine();
			}
		for(int i=0;i<name.length;i++) {
			System.out.println("enter the employee"+(i+1)+":"+name[i]);
		
		}
		sc.close();
	}

}
