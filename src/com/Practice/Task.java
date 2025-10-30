package com.Practice;

public class Task {
	
	// Task 5
	
	public static void main(String[] args) {
		for (int i=1;i<=3;i++) {
			for(int j=i+1;j<=i;j++) {
				System.out.println(j);
				
			}
			
		}
	}

}

//    i=1         i<=3       j=i+1        j<=i      print j      j++     print i      i++

//    i=1         1<=3 T    j=1+1=2       2<=1 F ----------------------->   1         1+1=2      
//                           
//    i=2         2<=3 T    j=2+1=3       3<=2 F ----------------------->   2         2+1=3
//                            
//    i=3         3<=3 T    j=3+1=4       4<=3 F ------------------------>  3         3+1=4
//
//    i=4         4<=3 F   --------------------------------------------------> LOOP TERMINATE 