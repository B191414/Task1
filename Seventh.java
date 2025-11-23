//7. Create a Java program that declares a constant PI using the final keyword and calculates the area of a circle for a given radius.
package Task1;
import java.util.*;
public class Seventh {
	 public static void main(String[] args) {

	        final double PI = 3.14159;

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter radius: ");
	        double radius = sc.nextDouble();

	        double area = PI * radius * radius;

	        System.out.println("Area of Circle: " + area);
	        sc.close();
	    }
	

}
