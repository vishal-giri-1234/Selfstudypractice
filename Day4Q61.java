/*date 15/05/2026 */

/*Q61 Recursive sum of digits  */
import java.util.*;
public class Day4Q61{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
			int a[][]=new int [3][3];
			int b[][]=new int [3][3];
			int sum[][]=new int [3][3];
			
			System.out.println("Enter the first arryas");
			for(int i=0;i<a.length;i++){
				for(int j=0;j<a.length;j++){
					a[i][j]=sc.nextInt();
				}
			}
			System.out.println("Enter the second arryas");
			for(int i=0;i<a.length;i++){
				for(int j=0;j<a.length;j++){
					b[i][j]=sc.nextInt();
		}
	}
	System.out.println("sum");
			for(int i=0;i<a.length;i++){
				for(int j=0;j<a.length;j++){
					sum[i][j]=a[i][j]+b[i][j];
		}
	}
	
			for(int i=0;i<sum.length;i++){
				for(int j=0;j<sum.length;j++){
					System.out.println(sum[i][j]);
					
				}
			}
	

		}
}

