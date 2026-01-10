package OPPS;

public class MethodOverloading {

	public static void main(String[] args) {
		
		MethodOverloading Method1= new MethodOverloading();
		Method1.add(10, 20);
		Method1.add(10,20,30);
		Method1.add(10,20,30,40);

	}
	
	public void add(int a, int b) {
		System.out.println(a+b);	
		
	}
	
     public void add(int a, int b, int c) {
    	 System.out.println(a+b+c);
		
	}
     
     public void add(int a, int b, int c , int d) {
    	 System.out.println(a+b+c+d);
		
	}
}

