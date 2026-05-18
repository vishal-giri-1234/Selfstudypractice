/*date 14/05/2026 */

/*Q52  Recursive Fibonacci  */

import java.util.*;
public class Day3Q52{
	public static void main (String[]args){
		Scanner sc= new Scanner (System.in);
		System.out.println("enter the n");
		int n=sc.nextInt();
		

		for(int i=0;i<n;i++){
		System.out.println(fabinacci(i)+" ");
		}
		
		
	}
	 public static int fabinacci(int n){
		if(n==0){
			return 0;
		}
		if(n==1){
			return 1;
		}
		return fabinacci(n-1)+fabinacci(n-2);
	 }
}

