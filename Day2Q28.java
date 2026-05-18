/*date 13/05/2026 */

/*Q28 binary search*/


import java .util.*;
public class Day2Q28{
	public static void main(String[]args){
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the size");
		int n=sc.nextInt();
		int a[]=new int[n];
		System.out.println("Enter the values");
		for(int i=0;i<n;i++){
			a[i]=sc.nextInt();
		}
		System.out.println("Enter target");
		int target=sc.nextInt();
	    int ans =-1;	

        for (int i = 0; i < n; i++) {
           if(a[i]==target){
		   ans=i;
		   break;
		
		}
	
		}
		System.out.println(ans);
		
	}
}
