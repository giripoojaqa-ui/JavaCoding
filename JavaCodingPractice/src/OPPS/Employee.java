package OPPS;

public class Employee {
	
	public static void main (String[] args) {
		
		Employee Employee1 = new Employee();
		
		Employee1.printEmployee();
		System.out.println(Employee1.EmployeeDep);
		
		//obj is created inside main method only
		//class name and constructor name should be same
		
	}

	String EmployeeName = "Pooja";
	
	String EmployeeDep = "QA";
	
	public void printEmployee() {
		
		System.out.println(EmployeeName);
		System.out.println(EmployeeDep);
		
		
	}
}