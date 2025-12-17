import java.util.Scanner;

class Subtract {

    void subtract(int a, int b) {
        System.out.println("Result: " + (a - b));
    }

    void subtract(int a, int b, int c) {
        System.out.println("Result: " + (a - b - c));
    }

    void subtract(double a, double b) {
        System.out.println("Result: " + (a - b));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Subtract obj = new Subtract();

        System.out.print("Enter two integers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        obj.subtract(a, b);

        System.out.print("Enter three integers: ");
        int x = sc.nextInt();
        int y = sc.nextInt();
        int z = sc.nextInt();
        obj.subtract(x, y, z);

        System.out.print("Enter two double values: ");
        double d1 = sc.nextDouble();
        double d2 = sc.nextDouble();
        obj.subtract(d1, d2);
    }
}

