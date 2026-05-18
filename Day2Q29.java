/*date 13/05/2026 */

/*Q29  Count even and odd numbers*/


import java .util.*;
public class Day2Q29{
	public static void main(String[]args){
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the size");
		int n=sc.nextInt();
		int a[]=new int[n];
		System.out.println("Enter the values");
		for(int i=0;i<n;i++){
			a[i]=sc.nextInt();
		}
		int evencount=0;
		int oddcount=0;
	     for(int i=0;i<n;i++){
		if(a[i]%2==0){
			evencount++;	
		}
		else{
			oddcount++;
		}
		}
		System.out.println("Evencount:"+evencount);
		System.out.println("oddcount:"+oddcount);
		
		
		
		
	}
}
