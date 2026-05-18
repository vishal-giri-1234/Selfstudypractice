/*date 13/05/2026 */

/*Q30 copy arrays element*/


import java .util.*;
public class Day2Q30{
	public static void main(String[]args){
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the size");
		int n=sc.nextInt();
	int b[]=new int[n];
		int a[]=new int[n];
		System.out.println("Enter the values");
		for(int i=0;i<n;i++){
			a[i]=sc.nextInt();
		}
		
	     for(int i=0;i<n;i++){
			 b[i]=a[i];
		
	}
	for(int i=0;i<n;i++){
	System.out.print(b[i]+" ");
		
	}
	
}
}
