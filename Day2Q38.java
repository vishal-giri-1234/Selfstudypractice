/*date 13/05/2026 */

/*Q 38 Swap alternate elements —*/


import java .util.*;
public class Day2Q38{
	public static void main(String[]args){
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the size");
		int n=sc.nextInt();
	    int a[]=new int[n];
		System.out.println("Enter the values");
		for(int i=0;i<n;i++){
			a[i]=sc.nextInt();
			
		}
		System.out.println("Alternate elements");
		for(int i=0;i<n-1;i=i+2){
		int temp=a[i];
		a[i]=a[i+1];
		a[i+1]=temp;
		}
		for(int i=0;i<n;i++){
		System.out.println(a[i]);
		}
	}
}