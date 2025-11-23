package Task1;

public class Second {
	
	public static void main(String args[])
	{
		int age=20;
		String studentName= "Venky";
		float accountBalance= 500000.560f;
		double salary_per_month=45000.50;
		boolean isActive= true;
		 // Invalid identifiers (commented & corrected below):

        // int 1value = 10;   ... Invalid: cannot start with number
        int value1 = 10;

        // String student-name = "abc"; .... Invalid: '-' not allowed
        String studentNameCorrect = "Venky";

        // float class = 3.14f; ...Invalid: reserved keyword
        float classValue = 3.14f;

        // boolean my var = false; ... Invalid: space not allowed
        boolean myVar = false;

        System.out.println("Corrected Identifiers: " + value1 + ", " + studentNameCorrect);
		
		
	}

}
