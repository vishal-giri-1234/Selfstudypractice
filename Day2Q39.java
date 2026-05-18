/*date 13/05/2026 */

/*Q 39 find smallest elements */


import java .util.*;
public class Day2Q39{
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
		for(int i=0;i<n;i++){
		if (a[i]>max){
		  max=a[i];           }
		}
		System.out.println(max);
		
	}
}