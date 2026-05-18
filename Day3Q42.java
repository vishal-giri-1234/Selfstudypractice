/*date 14/05/2026 */

/*42 Function to swap two numbers */


import java .util.*;
public class Day3Q42{
	public static void main(String[]args){
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the a");
		int num1=sc.nextInt();
		
		System.out.println("Enter the b");
		int num2=sc.nextInt();
		swap(num1,num2);
		}
		public static int add(int num1,int num2){
			int sum =num1+num2;
			return sum;
		}
		public static void swap(int a,int b){
			int temp=a;
			  a=b;
			  b=temp;
			  System.out.println("after swap");
			  System.out.println("a="+a);
			  System.out.println("b="+b);
		}
}