/*date 14/05/2026 */

/*Q43 Function to check prime number */


import java .util.*;
public class Day3Q43{
	public static void main(String[]args){
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the 1num");
		int num=sc.nextInt();
		isPrime(num);
		
		}
		public static void  isPrime(int n){
		          int count=0;
				  for(int i=1;i<=n;i++){
				    if(n%i==0){
					count++;
					}
				  }
					if(count==2){
					System.out.println("is prime num");
		          }
				  else{
				  System.out.println("is not prime num");
				  }
			
		}
}

