/*date 14/05/2026 */

/*Q50 Function returning largest of three numbers  */

import java.util.*;
public class Day3Q50{
	public static void main (String[]args){
		Scanner sc= new Scanner (System.in);
		System.out.println("enter the a");
		int a=sc.nextInt();
		System.out.println("enter the b");
		int b=sc.nextInt();
		System.out.println("enter the c");
		int c=sc.nextInt();
		int ans = largest(a,b,c);
		System.out.println("largest="+ans);
		
		
	}
	 public static int largest(int a,int b,int c){
		 if(a>=b&&a>=c){
			 return a;
		 }
		 else if(b>=a&&b>=c){
			 return b;
		 }
		 else{
			 return c;
		 }
	 }
}

