/*date 13/05/2026 */

/*Q23 Find sum of elements*/


import java .util.Scanner;
public class Day2Q23{
	public static void main(String[]args){
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the size");
		int n=sc.nextInt();
		int a[]=new int[n];
		System.out.println("Enter the values");
		for(int i=0;i<n;i++){
			a[i]=sc.nextInt();
		}
		int sum=0;
		for(int i=0;i<n;i++){
		sum=sum+a[i];
		
		}
System.out.println(sum);		
		}
		
	}
