/*date 13/05/2026 */

/*Q32 find second largest element*/


import java .util.*;
public class Day2Q32{
	public static void main(String[]args){
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the size");
		int n=sc.nextInt();
	    int a[]=new int[n];
		System.out.println("Enter the values");
		for(int i=0;i<n;i++){
			a[i]=sc.nextInt();
		}
		int max=a[0];
		int secmax=a[0];
		if(n<2){
			System.out.println("cant find");
			
		}
		for(int i=0;i<n;i++){
			if(a[i]>max){
				secmax=max;
				max=a[i];
			}
			else if(a[i]<max&&a[i]>secmax){
				secmax=a[i];
			
			}
		    }
			if(max==secmax){
				System.out.println("not second max");
			}
			else{
				System.out.println("second max is"+secmax);
			}
		
	    
	
	
}
}