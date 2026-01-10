package OPPS;

public class Inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Dog dog1 = new Dog ();
		dog1.sound();
	//	dog1.eat();

	}

}

class Animal{
	
	void sound() {
		
		System.out.println("Animal goes ba ba");
	}
}

class Dog extends Animal {
	
	void sound() {
		
		System.out.println("Dog barks");
		
	}
	
}
