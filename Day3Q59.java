/*date 14/05/2026 */

/*Q59 Recursive decimal to binary  */

import java.util.*;
public class Day3Q59{
	public static void main (String[]args){
		Scanner sc= new Scanner (System.in);
		System.out.println("enter the decimal number");
		int n=sc.nextInt();
		System.out.println("binary=");
		decimalTobinary(n);
		
		}
		public static void  decimalTobinary(int n){
			if(n==0){
				return ;
			}
			decimalTobinary(n/2);
			System.out.println(n%2);
		}
		
		}