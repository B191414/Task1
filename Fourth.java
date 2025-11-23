//4. Write a Java program that reads an integer value, converts it to float and double (widening), then converts it back to byte (narrowing). Display all values.
package Task1;
import java.util.*;

public class Fourth {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int num = sc.nextInt();

        float f = num;   // widening
        double d = num;  // widening

        byte b=(byte) num ;// narrowing

        System.out.println("Integer: " + num);
        System.out.println("Float: " + f);
        System.out.println("Double: " + d);
        System.out.println("Byte (after narrowing): " + b);
        sc.close();
    }

}
