package klu;

public class Check {

	public static void main(String[] args) {
		int age = Integer.parseInt(args[0]);
		if(age > 18) {
			System.out.println("Eligible to vote");
		}else {
			System.out.println("Not eligible to vote");
		}
		
	}

}
