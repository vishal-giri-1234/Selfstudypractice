/*date 14/05/2026 */

/*Q46 Function to find GCD*/


import java .util.*;
public class Day3Q46{
	public static void main(String[]args){
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the 1num");
		int num1=sc.nextInt();
		System.out.println("Enter the 2num");
		int num2=sc.nextInt();
		
		int ans =calculate(num1,num2);
		System.out.println("ans="+ans);
		
		
		}
		public static int calculate(int num1, int num2){
		          
				 while(num2!=0){
					 int temp=num2;
					 num2=num1%num2;
					 num1=temp;
					 
					 
				 }
				 return num1;
			
		}
}

