/*20/05/2026*/

/*Q.141 Rotate matrix 90 degrees */
import java.util.Scanner;
public class Day8Q141{
	public static void main(String[]args){
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter size of matrix");
		        int n= sc.nextInt();
			int [][]matrix =new int[n][n];
			System.out.println("Enter matrix element");
			for(int i=0;i<n;i++){
				for(int j=0;j<n;j++){
					matrix[i][j]=sc.nextInt();
				}
				
				}
				for(int i=0;i<n;i++){
				for(int j=i;j<n;j++){
					int temp=matrix[i][j];
					matrix[i][j]=matrix[j][i];
					matrix[j][i]=temp;
				
				}
			}
			for(int i=0;i<n;i++){
				int start =0;
				int end=n-1;
				while(start < end){
					int temp=matrix[i][start];
					matrix[i][start]=matrix[i][end];
					matrix[i][end]=temp;
					start++;
					end--;
				}
				
		   }
		   System.out.println("matrix after 90 degrees rotation");
		   for(int i=0;i<n;i++){
				for(int j=0;j<n;j++){
					System.out.print(" "+matrix[i][j]);
				}
				System.out.println();
		   }
		   
		}
		
	}
