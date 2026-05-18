/*date 14/05/2026 */

/*Q48 check armstrong number*/


import java.util.*;
public class Day3Q48{
public static void main(String[]args){
	Scanner sc=new Scanner (System.in);
	System.out.println("Enter the number");
	int num=sc.nextInt();
	boolean ans= isArmstrong(num);
	if(ans){
		System.out.println("is armstrong");
	}else{
		System.out.println("not armstrong");
	}
}
	public static boolean isArmstrong(int n){
		int original=n;
		int sum=0;
		while(n>0){
			
			int digit=n%10;
			sum=sum+(digit*digit*digit);
			n=n/10;
		}
		return sum==original;
	}
	
}
