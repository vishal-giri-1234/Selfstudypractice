/*date 14/05/2026 */

/*Q41 Function to add two numbers */


import java .util.*;
public class Day3Q41{
	public static void main(String[]args){
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the 1num");
		int num1=sc.nextInt();
		
		System.out.println("Enter the 2num");
		int num2=sc.nextInt();
		int result=add(num1,num2);
		System.out.println(result);
		}
		public static int add(int num1,int num2){
			int sum =num1+num2;
			return sum;
		}
}