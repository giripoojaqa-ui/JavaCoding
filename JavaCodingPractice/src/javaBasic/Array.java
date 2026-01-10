package javaBasic;

public class Array {

	public static void main(String[] args) {
		
	//	String StudentName[] = new String [5]; //creating array
//		
//		StudentName[0] = "Nivaan"; //ELEMENT//assinging value in array
//		StudentName[1] = "Neil";
//		StudentName[2] = "Niva";
//		StudentName[3] = "Neeraj";
//		StudentName[4] = "Pooja";
		
		String  StudentName [] = {"Nivaan","Neil","Niva","Neeraj","Pooja"};
	//	System.out.println(StudentName[1]); //getting specific element from array
		
		for (int i = 0; i <StudentName.length; i++) {
			System.out.println(StudentName[i]);
			
		}
		
		

	}

}
