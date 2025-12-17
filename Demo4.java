import java.util.Scanner;

class Rectangle {
    double length;
    double breadth;

    Rectangle() {
        length = 0;
        breadth = 0;
    }

    Rectangle(double l, double b) {
        length = l;
        breadth = b;
    }

    double area() {
        return length * breadth;
    }
}

public class Demo4 {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle();
        System.out.println("Area (default constructor) = " + r1.area());

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length: ");
        double length = sc.nextDouble();
        System.out.print("Enter breadth: ");
        double breadth = sc.nextDouble();

        Rectangle r2 = new Rectangle(length, breadth);
        System.out.println("Area (parameterized constructor) = " + r2.area());
    }
}

