package com.Practice;

public class Task1 {
	public static void main(String[] args) {
		for(int i=1;i<=3;i++) {
			for(int j=1;j<=3;j++) {
				System.out.println(j);
			}
				
		}
	}

}


//    i=1          i<=3        j=1       j<=3    print j   j++    print i    i++ 
//    
//    i=1          1<=3 T      j=1       1<=3 T     1      1+1=2   
//                             j=2       2<=3 T     2      2+1=3
//                             j=3       3<=3 T     3      3+1=4
//                             j=4       4<=3 F ----------------->   1       1+1=2
//    i=2          2<=3 T      j=1       1<=3 T     1      1+1=2
//                             j=2       2<=3 T     2      2+1=3
//                             j=3       3<=3 T     3      3+1=4
//                             j=4       4<=3 F ------------------>  2       2+1=3
//    i=3          3<=3 T      j=1       1<=3 T     1      1+1=2
//                             j=2       2<=3 T     2      2+1=3 
//                             j=3       3<=3 T     3      3+1=4
//                             j=4       4<=3 F  ----------------->  3       3+1=4
//    i=4          4<=3 F  -------------------------------------------->    LOOP TERMINATEDṇ


