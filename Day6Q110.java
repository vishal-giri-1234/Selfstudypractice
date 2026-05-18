/*18/05/2026*/

/* 110 selection sort*/

import java.util.Scanner;


public class Day6Q110{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter array elements:");

        for(int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
		System.out.println("selection sort");
		for(int i=0;i<n-1;i++){
			for(int j=i+1;j<n;j++){
			if(a[j]>a[j]){
				int temp=a[i];
			a[i]=a[j];
			a[j]=temp;
				
			}
			}
		}
		for(int i=0;i<n;i++){
			System.out.print(a[i]);
		}
		
		}
		}
		
