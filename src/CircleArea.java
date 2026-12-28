import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class CircleArea {
    static double circleArea(double radius){
        if(!Double.isFinite(radius) || radius < 0){
            throw  new IllegalArgumentException("radius must be finite , non-negative number, but it was %s".formatted(radius));
        }
        double area = Math.PI * radius * radius;
        if(!Double.isFinite(area)){
            throw  new IllegalArgumentException("Radius is too large :%s".formatted(radius));
        }
        return area;
    }
    public static void main(String[] args) {
        try(Scanner in =new Scanner(System.in)){
            System.out.println("Please enter the radius of the circle:");
            double radius = in.nextDouble();
            double area =  circleArea(radius);
            System.out.printf("Area of the circle = %.2f%n",area);
        }catch (InputMismatchException e){
            System.out.println("please enter a valid radius for the circle");
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }catch (NoSuchElementException e){
            System.out.println("No input provided");
        }
    }
}
