/*date 14/05/2026 */

/*Q58 Recursive GCD  */

import java.util.*;
public class Day3Q58{
	public static void main (String[]args){
		Scanner sc= new Scanner (System.in);
		System.out.println("enter the number a");
		int a=sc.nextInt();
		System.out.println("enter the number b");
		int b=sc.nextInt();
		int ans =gcd(a,b);
		System.out.println("GCD="+ans);
		
		}
		public static int gcd(int a,int b){
			if(b==0){
				return a;
			}
			return gcd(b,a%b);
		}
		
		}