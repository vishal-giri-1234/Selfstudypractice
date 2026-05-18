/*date 15/05/2026 */
/*Q  77 Find sum of diagonal elements */

import java.util.*;

public class Day4Q77{
	public static void main (String[]args){
		Scanner sc=new Scanner (System.in);
		System.out.println("enter matrix");
		int a[][]=new int[3][3];
		int sum=0;
		for(int i=0;i<3;i++){
			for(int j=0;j<3;j++){
				a[i][j]=sc.nextInt();
			}
		}
		for(int i=0;i<3;i++){
			sum=sum+a[i][i];
		}
		System.out.println("sum"+sum);
		
	}
}