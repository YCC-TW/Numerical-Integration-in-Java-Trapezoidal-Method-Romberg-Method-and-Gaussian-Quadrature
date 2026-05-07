import java.util.Scanner;
/**
 * Trapezoidal method for project 3.
 *
 * @Yu-Cheng Chang
 * @04-11-2022
 */
public class Project3
{
    public static void main(String args[]) {
        Scanner n = new Scanner(System.in);
        System.out.println("Please enter lower limit: ");
        double lowerLimit = n.nextDouble();
        System.out.println("Please enter upper limit: ");
        double upperLimit = n.nextDouble();
        System.out.println("Please enter panel size: ");
        double panel = n.nextDouble();
        
        Trapezoidal t = new Trapezoidal(lowerLimit, upperLimit, panel);
        double result = t.trapezoidal();
        
        System.out.println("Result is " + result);
    }
}
