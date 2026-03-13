
package inchtocmconverter;
import java.util.Scanner;

public class InchToCmConverter {

    
    public static void main(String[] args) {
    Scanner inp=new Scanner(System.in);
    
        System.out.print("Enter the length in inches: ");
        double inch = inp.nextDouble();

        double cm = inch * 2.54;

        System.out.println("The length in centimeters is: " + cm);

       
    }
    
}
