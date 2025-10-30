package com.Practice;

public class Employee {
	// Global Variable
	
	    String empName;
	    int empNo;

	    // Static global variable
	    static String location;

	    void setDetails(String name, int no, String loc) {
	    	//Local variable
	        empName = name;   
	        empNo = no;        
	        location = loc;    
	    }

	    void display() {
	       
	        System.out.println("Employee Name: " + empName);
	        System.out.println("Employee Number: " + empNo);
	        System.out.println("Location: " + location);
	    }

	    public static void main(String[] args) {
	        
	        Employee emp1 = new Employee();
	        emp1.setDetails("Amir", 001, "Chennai");
	        emp1.display();

	
	    }
	}



