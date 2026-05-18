/*/*date 13/05/2026 */

/*Q22 find min number*/


import java .util.Scanner;
public class Day2Q22{
	public static void main(String[]args){
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the size");
		int n=sc.nextInt();
		int a[]=new int[n];
		System.out.println("Enter the values");
		for(int i=0;i<n;i++){
			a[i]=sc.nextInt();
		}
		int min=a[0];
		for(int i=0;i<n;i++){
		if(a[i]<min){
			min=a[i];
		}	
		}
		System.out.println("min"+min);
	}
}