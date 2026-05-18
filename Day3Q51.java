/*date 14/05/2026 */

/*Q51 Recursive factorial*/

import java.util.*;
public class Day3Q51{
	public static void main (String[]args){
		Scanner sc= new Scanner (System.in);
		System.out.println("enter the num");
		int n=sc.nextInt();
		
		int ans = factorial(n);
		System.out.println(ans);
		
		
	}
	 public static int factorial(int n){
		 if(n==0||n==1){
			 return 1;
		 }
		 return n*factorial(n-1);
	 }
}

