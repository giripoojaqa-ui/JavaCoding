package javaCoding;

public class CountCharOccurance {

	public static void main(String[] args) {
		
		String name = "Pooja";
		
		int totalcount = name.length();
		
		int totalcount_afterRemove = name.replace("o", "").length();
		
		int count = totalcount-totalcount_afterRemove;
		
        System.out.println("o is repeated = "+count+ " times.");
	}

}
