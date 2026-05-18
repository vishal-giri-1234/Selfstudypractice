/*date 15/05/2026 */
/*Q   76 Print matrix in wave form */


import java.util.Scanner;
public class Day4Q76{
	public static void main(String[]args){
		Scanner sc= new Scanner(System.in);
		System.out.println("enter matrix");
		int a[][]=new int[3][3];
		
		for(int i=0;i<3;i++){
			for(int j=0;j<3;j++){
				a[i][j]=sc.nextInt();
			}
		}
		System.out.println("wave from");
		for(int j=0;j<3;j++){
			if(j%2==0){
				for (int i=0;i<3;i++) {
                    System.out.print(a[i][j] + " ");
                }
			}
			 else {

                for (int i = 2; i >= 0; i--) {
                    System.out.print(a[i][j] + " ");
                }
            }
		}
	}
}