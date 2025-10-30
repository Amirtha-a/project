package com.Practice;

public class TaskLi {
	
	public static void main(String[] args) {
		//Literal
		String S1="Amir";
		String S2="Amir";
		System.out.println("Q1:Literal ");
		System.out.println("--------------");
		
		System.out.println(System.identityHashCode(S1));
		System.out.println(System.identityHashCode(S2));
		
		
		//Non-Literal
		StringBuilder S3=new StringBuilder("Amir");
		StringBuilder S4=new StringBuilder("Amir");
		System.out.println("\nQ2:Non-Literal");
		System.out.println("-----------");
		
		System.out.println(System.identityHashCode(S3));
		System.out.println(System.identityHashCode(S4));
		
		//Question 1.2
		
		StringBuilder S5=new StringBuilder("Neha");
		StringBuilder S6=new StringBuilder("Ramya");
		StringBuilder S7=new StringBuilder("NehaRamya");
		
		System.out.println("\nQ3:Non-Literal String");
		System.out.println("------------------");
		System.out.println(System.identityHashCode(S5));
		System.out.println(System.identityHashCode(S6));
		System.out.println(System.identityHashCode(S7));
		
		//Questuon 1.3
		String S8="Neha";
		String S9="Ramya";
		String S10="NehaRamya";
		System.out.println("\nQ4:Literal String");
		System.out.println("----------------");
		
		System.out.println(System.identityHashCode(S8));
		System.out.println(System.identityHashCode(S9));
		System.out.println(System.identityHashCode(S10));
		}
}