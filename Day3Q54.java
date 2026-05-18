import java.util.*;
public class Day3Q54{
	public static void main (String[]args){
		Scanner sc= new Scanner (System.in);
		System.out.println("enter the base");
		int base=sc.nextInt();
		System.out.println("enter the power");
		int power=sc.nextInt();
		int ans =calculate(base,power);
		System.out.println(ans);
		
		
	}
	 public static int calculate(int base,int power){
		
		if(power==0){
			return 1;
		}
		return base*calculate(base,power-1);
	 }
}

