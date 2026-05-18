/*18/05/2026*/

/*107 Maximum subarray sum */

import java.util.Scanner;


public class Day6Q107 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter array elements:");

        for(int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
		int maxsum=a[0];
		int currentsum=0;
		for(int i=0;i<n;i++){
			currentsum=currentsum+a[i];
			if(currentsum>maxsum){
				maxsum=currentsum;
			}
			if(currentsum<0){
				currentsum=0;
			}
			
		}
		System.out.println("Maximum subarray sum is: " + maxsum);
		
		
		}
		}