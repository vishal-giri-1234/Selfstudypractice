/*date 13/05/2026 */

/*Q25 revers array*/


import java .util.Scanner;
public class Day2Q25{
	public static void main(String[]args){
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the size");
		int n=sc.nextInt();
		int a[]=new int[n];
		System.out.println("Enter the values");
		for(int i=0;i<n;i++){
			a[i]=sc.nextInt();
		}
		int left=0;
		int right=a.length-1;
		while(left<right){
		   int temp=a[left];
		   a[left]=a[right];
		temp=a[left];
		
			
		}
for(int i=0;i<n;i++){
	System.out.println(a[i]);
}
		
		}

		}
