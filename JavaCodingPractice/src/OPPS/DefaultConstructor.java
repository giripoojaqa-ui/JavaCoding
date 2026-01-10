package OPPS;

public class DefaultConstructor {
	
	public static void main(String[]args) {
		
		Person per1 = new Person();
		per1.Person1();
		
	}
	
	}

 class Person {
	 
	 String print;
	 int num;
	
	public void Person1() {   
		
		System.out.println("Hello World");
		System.out.println(print);
		System.out.println(num);
	}

		
	}


