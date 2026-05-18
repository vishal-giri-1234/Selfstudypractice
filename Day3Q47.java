/*date 14/05/2026 */

/*Q47 Function to find lcm*/


import java .util.*;
public class Day3Q47{
	public static void main(String[]args){
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the 1num");
		int num1=sc.nextInt();
		System.out.println("Enter the 2num");
		int num2=sc.nextInt();
		
		int ans =lcm(num1,num2);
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
		public static int lcm(int num1,int num2){
		        return (num1*num2)/calculate(num1,num2);
		         
				 
				 }
}

