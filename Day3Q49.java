/*date 14/05/2026 */

/*Q49 Function to print Fibonacci series */

import java.util.*;
public class Day3Q49{
	public static void main (String[]args){
		Scanner sc= new Scanner (System.in);
		System.out.println("enter the number");
		int n=sc.nextInt();
		fibonacci(n);
		
	}
	 public static void fibonacci(int n){
		 int a=0;
		 int b=1;
		  System.out.print(a+" "+b+" ");
		 for(int i=3;i<=n;i++){
			 int c=a+b;
			 System.out.print(c+" ");
			 
			 a=b;
			 b=c;
			 
		 }
	 }
}

