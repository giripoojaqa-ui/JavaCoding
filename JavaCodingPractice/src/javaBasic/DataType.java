package javaBasic;

public class DataType {

	//data type //String
	String name = "Ram";
	
	//int, long, short, byte
	 byte age = 25;
	 int zipcode = 75070;
	
	//float, double
	//java thinks every decimal in java is double thatwhy in float value we have to mention f.
	
	public static void main(String args[]) {
		float salary = 5000.12345f; //it maintain only 4 numbers after decimal
		double salary1= 6000.123456789;//it maintain more decimal number
		
		//boolean, char
		boolean isEmployee = true;
		char grade = 'A';
		
		
		System.out.println(salary);
		System.out.println(salary1);
		System.out.println(isEmployee);
		System.out.println(grade);
		
	}
}
