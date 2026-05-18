/*/*18/05/2026*/

/*103 Rotate Array left*/

import java.util.Scanner;


public class Day6Q103 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter array elements:");

        for(int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
		int total=(n+1)*(n+2)/2;
		 int sum=0;
		 for(int i=0;i<n;i++){
			 sum=sum+a[i];
		 }
		 int missing=total-sum;
		 System.out.println(missing);
		
		}
		}