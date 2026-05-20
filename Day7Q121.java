/*19/05/2026*/

/*121 Function overloading example */

class Day7Q121{
	void add(int a,int b){
		System.out.println(a+b);
	}
	void add(int a,int b,int c){
		System.out.println(a+b+c);
	}
	public static void main(String[]args){
		Day7Q121 d= new Day7Q121();
            d.add(10,20);
             d.add(10,20,30);			
	
	}
}