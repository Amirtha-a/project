package com.Practice;
import java.util.Scanner;

public class Matrix {
	public static void main(String[] args) {
		
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter the row:");
	int rows =sc.nextInt();
			System.out.println("Enter the col:");
	int cols=sc.nextInt();
	
	int[][] matrix=new int[rows][cols];

	 System.out.println("enter the matrix elements:");
	 for(int i=0;i<rows;i++) {
       for(int j=0;j<cols;j++) {
    	  matrix[i][j]=sc.nextInt();    	   
       }   
       }
	 int sum=0;
	for(int i=0;i<rows;i++) {
		for(int j=0;j<cols;j++) {
			sum+=matrix[i][j];
			
		}
	}
	
	System.out.println("sum of all element="+sum);
	
	sc.close();
	}
	
}
