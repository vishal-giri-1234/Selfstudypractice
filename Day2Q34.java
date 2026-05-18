/*date 13/05/2026 */

/*Q34 Print even index elements*/


import java .util.*;
public class Day2Q34{
	public static void main(String[]args){
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the size");
		int n=sc.nextInt();
	    int a[]=new int[n];
		System.out.println("Enter the values");
		for(int i=0;i<n;i++){
			a[i]=sc.nextInt();
			
		}
		System.out.println("even index");
		for(int i=0;i<n;i++){
		if(i%2==0){
			System.out.println(a[i]+" ");
		}
		}
	}
}