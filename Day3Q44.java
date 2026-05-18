/*date 14/05/2026 */

/*Q44 Function to calculate factorial */


import java .util.*;
public class Day3Q44{
	public static void main(String[]args){
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the num");
		int num=sc.nextInt();
		int ans =factorial(num);
		System.out.println(ans);
		
		
		}
		public static int factorial(int n){
		          int count=0;
				  int fact=1;
				  for(int i=1;i<=n;i++){
				    fact=fact*i;
				  }
					return fact;
			
		}
}

