/*15/05/2026*/

/*80 Count even and odd numbers in
matrix*/
import java.util.*;
public class Day4Q80 {
	public static void main(String[]args){
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter matrix");
		int a[][]=new int[3][3];
		int even =0;
		int odd=0;
		for(int i=0;i<3;i++){
			for(int j=0;j<3;j++){
				a[i][j]=sc.nextInt();
			}
		}
		for(int i=0;i<3;i++){
			for(int j=0;j<3;j++){
				if(a[i][j]%2==0){
					even++;
				}
				else{
					odd++;
				}
			}
		}
		System.out.println("Even numbers = " + even);
        System.out.println("Odd numbers = " + odd);
	}
}

