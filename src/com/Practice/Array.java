package com.Practice;
import java.util.Scanner;

public class Array {
	
	
	public static void main(String[] args) {
		
		Scanner fish =new Scanner(System.in);
		int mark[]=new int[5];
		 int total=0;                                                                       
		for(int i=0;i<mark.length;i++) {
			System.out.println("mark:");
			mark[i]=fish.nextInt();
			
			total=total+mark[i];
			
		}
		
		 System.out.println("Total="+total);
		
		fish.close();
			
			}
		
		
		
		}
			

	

