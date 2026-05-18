/*18/05/2026*/

/*106  Triplet with given sum */

import java.util.Scanner;


public class Day6Q106 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter array elements:");

        for(int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
		 Arrays.sort(a);
		
		System.out.println(" Triplet with given sum");
	for(int i=0;i<n;i++){
		for(int j=i+1;j<n;j++){
			for(int k=j+1;k<n;k++){
			if(a[i]+a[j]+a[k]==0){
				System.out.println(a[i]+" "+a[j]+" "+a[k]);
			}
		}
	}
	}
		}
		}