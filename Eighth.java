//8. Write a Java program to test type compatibility by assigning different data types to each other (e.g., float to int, int to double, char to int). Identify which require explicit casting.
package Task1;

public class Eighth {
	 public static void main(String[] args) {

	        int i = 100;
	        double d = i;  // int → double (widening)

	        double d2 = 99.99;
	        int i2 = (int) d2;  // double → int (narrowing)

	        char c = 'A';
	        int i3 = c;  // char → int (widening)

	        float f = 12.56f;
	        int i4 = (int) f;  // float → int (narrowing)

	        System.out.println("int to double: " + d);
	        System.out.println("double to int: " + i2);
	        System.out.println("char to int: " + i3);
	        System.out.println("float to int: " + i4);
	    }
	

}
