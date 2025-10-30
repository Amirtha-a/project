package com.Practice;

public class question1 {
	
	public static void main(String[] args) {

	 int i=0;
	 int j=i;
			j=i++ +j;
			System.out.println(i+"-"+j); 
	}

}

//  i=0      j=i      j=i++      +j 
//  i=0      j=0      j=0+1=1     1