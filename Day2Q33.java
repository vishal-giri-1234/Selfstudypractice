/*date 13/05/2026 */

/*Q33 removing duplicate element*/


import java .util.*;
public class Day2Q33{
	public static void main(String[]args){
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the size");
		int n=sc.nextInt();
	    int a[]=new int[n];
		System.out.println("Enter the values");
		for(int i=0;i<n;i++){
			a[i]=sc.nextInt();
			
		}
		
		System.out.println("removing duplicate");
		for(int i=0;i<n;i++){
			boolean b=false;
			for(int j=0;j<i;j++){
				if(a[i]==a[j]){
					b=true;
					break;
				}
			}
			if(!b){
				System.out.println(a[i]+" ");
			}
			
			
		}
	}
}