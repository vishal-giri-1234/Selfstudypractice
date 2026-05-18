/*date 14/05/2026 */

/*Q45 Function to calculate power */


import java .util.*;
public class Day3Q45{
	public static void main(String[]args){
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the num");
		int base=sc.nextInt();
		System.out.println("Enter the power");
		int power=sc.nextInt();
		
		int ans =calculate(base,power);
		System.out.println("ans="+ans);
		
		
		}
		public static int calculate(int base, int power){
		          
				  int result=1;
				  for(int i=1;i<=power;i++){
				    result=result*base;
				  }
					return result;
			
		}
}

