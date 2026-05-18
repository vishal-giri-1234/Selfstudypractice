/*16/05/2026*/

/*81 String compression*/

import java.util.Scanner;
public class Day5Q81{
	public static void main(String[]args){
		Scanner sc= new Scanner (System.in);
		System.out.println("Enter  string");
		String str=sc.next();
		char[] chars = str.toCharArray();
		int index=0;
		for(int i=0;i<chars.length;i++){
			int count=1;
			while(i<chars.length-1&&chars[i]==chars[i+1]){
				count++;
				i++;
			}
		chars[index++]=chars[i];
		if(count>1){
			String s=count+"";
			
			for(int j=0;j<s.length();j++){
				chars[index++]=s.charAt(j);
			}
		}
		}
		System.out.println("output");
		for(int i=0;i<index;i++){
			System.out.print(chars[i]);
		}
	}
	
}