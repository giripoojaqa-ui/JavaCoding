package OPPS;

public class MethodOverridding {

	public static void main(String[] args) {
		
	//	Season obj = new Season();
	//	obj.spring();
		
		
		Season1 obj = new Season1();
		obj.spring();

	}

}

class Season1 {
	
	void spring() {
		System.out.println("It's raining outside");
		
	}
}

class Season extends Season1{
	
	void spring() {
		System.out.println("It's beautiful outside");
		
	}
}


