/*18/05/2026*/

/* 111  Insertion sort*/

import java.util.Scanner;


public class Day6Q111{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter array elements:");

        for(int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
		System.out.println(" Insertion sort");
		for(int i=0;i<n;i++){
			int temp=a[i];
			int j=i-1;
			while(j >= 0 && a[j] > temp) {

                a[j + 1] = a[j];
                j--;
            }

            a[j + 1] =temp;
			
		}
		for(int i=0;i<n;i++){
			System.out.print(a[i]);
			
		}
		
		}
		}
		
