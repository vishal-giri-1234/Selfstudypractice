/*date 15/05/2026 */

/*Q 62 Subtract two matrices   */
import java.util.*;
public class Day4Q62{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
			int a[][]=new int [3][3];
			int b[][]=new int [3][3];
			int sub[][]=new int [3][3];
			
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
	System.out.println("sub");
			for(int i=0;i<a.length;i++){
				for(int j=0;j<a.length;j++){
					sub[i][j]=a[i][j]-b[i][j];
		}
	}
	
			for(int i=0;i<sub.length;i++){
				for(int j=0;j<sub.length;j++){
					System.out.println(sub[i][j]);
					
				}
			}
	

		}
}

