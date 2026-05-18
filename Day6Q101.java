/*18/05/2026*/

/*101. Rotate Array left*/

import java.util.Scanner;

public class Day6Q101{
public static void main(String[]args){
	Scanner sc=new Scanner (System.in);
		System.out.println("Enter the arrays size");
		int n=sc.nextInt();
		int a[]=new int[n];
		System.out.println("Enter the Arrays element");
		for(int i=0;i<n;i++){
			a[i]=sc.nextInt();
		}
		System.out.println("enter  rotat value");
		int k=sc.nextInt();
		for(int i=0;i<k;i++){
			int first=a[0];
			for(int j=0;j<n-1;j++){
				a[j]=a[j+1];
			}
			a[n-1]=first;
		}	
              System.out.println("after rotating left");
                for(int i=0;i<n;i++){
					System.out.print(a[i]+" ");
				}			  
		
	
}
}