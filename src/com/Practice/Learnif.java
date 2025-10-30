package com.Practice;

public class Learnif {
	public static void main(String[] args) {
		
	// if  condition
		int tam=30;
		int eng=37;
		
				if(tam>=35&&eng>=35) {
					System.out.println("pass in both subject");
				}
				
				else if(tam<35&&eng<35) {
						System.out.println("fail in both subject");
				 }
					else if(tam>35) {
					    System.out.println("Fail in English");
					}
				else {
				
				System.out.println("Fail in Tamil");
				}
	}

}


