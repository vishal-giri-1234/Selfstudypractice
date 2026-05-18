/*date 13/05/2026 */

/*Q 40  moves zeroez to end */


import java .util.*;
public class Day2Q40{
	public static void main(String[]args){
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the size");
		int n=sc.nextInt();
	    int a[]=new int[n];
		System.out.println("Enter the values");
		for(int i=0;i<n;i++){
			a[i]=sc.nextInt();
			}
	 
		    int temp[]=new int [n];
			int s=0;
			for(int i = 0; i < n; i++) {
			if(a[i]!=0){
				temp[s]=a[i];
				s++;
			}
			}
			for(int i = 0; i < n; i++) {
				System.out.println(temp[i]);
			}
		
	}
}