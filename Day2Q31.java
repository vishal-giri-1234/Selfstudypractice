/*date 13/05/2026 */

/*Q31 merge two arrays*/


import java .util.*;
public class Day2Q31{
	public static void main(String[]args){
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the  first size");
		int n=sc.nextInt();
	    
	    int a[]=new int[n];
		System.out.println("Enter the 1 arrays values");
		for(int i=0;i<n;i++){
			a[i]=sc.nextInt();
		}
		System.out.println("Enter the second size");
		int m=sc.nextInt();
	    int b[]=new int[m];
		System.out.println("Enter the 2  arrays values");
		for(int i=0;i<m;i++){
			b[i]=sc.nextInt();
		}
		for(int i=0;i<n;i++){
			System.out.println(a[i]);
		}
		for(int i=0;i<m;i++){
			System.out.println(b[i]);
		}
		
	
}
}
