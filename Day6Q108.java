/*18/05/2026*/

/*108 binary search*/

import java.util.Scanner;


public class Day6Q108{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter array elements:");

        for(int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
		
		System.out.println("enter key");
		int skey=sc.nextInt();
		int left=0;
		int right=a.length-1;
		while(left<=right){
			int mid=left+(right-left)/2;
		if(a[mid]==skey){
			System.out.println(mid);
			break;
		}
		else if(a[mid]<skey){
			left=mid+1;
			
		}
		else{
			right=mid-1;
		}
		}
		
		}
		}