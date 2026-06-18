
package application;
import entities.Rectangle;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Rectangle rectangle = new Rectangle();
        System.out.println("Enter the height and width of the rectangle.");
        System.out.println("width");
       rectangle.widh = sc.nextDouble();
        System.out.println("height");
       rectangle.height = sc.nextDouble();

        System.out.printf("%.2f%n", rectangle.area());
        System.out.printf("%.2f%n", rectangle.perimenter());
        System.out.printf("%.2f%n", rectangle.diagonal());


        sc.close();
    }
}