import java.util.InputMismatchException;
import java.util.Scanner;

public class PointsDistance {

    static double distance(double x1, double y1, double x2, double y2) {

        return Math.sqrt((x2 - x1) * (x2 - x1) + (y2 - y1) * (y2 - y1));
    }

    public static void main(String[] args) {

        try (Scanner in = new Scanner(System.in)) {
            System.out.println("Enter the points to calculate the distance:");
            System.out.println("enter x1:");
            double x1 = in.nextDouble();
            System.out.println("enter y1:");
            double y1 = in.nextDouble();
            System.out.println("enter x2:");
            double x2 = in.nextDouble();
            System.out.println("enter y2:");
            double y2 = in.nextDouble();
            double result = distance(x1, y1, x2, y2);
            System.out.printf("distance between two points is %.2f", result);
        } catch (InputMismatchException e) {
            System.out.println("Expected a numeric value from you...");
        }
    }
}
