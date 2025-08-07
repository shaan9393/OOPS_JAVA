import java.util.Scanner;

class Complex {
    double real;
    double imaginary;

    // Constructor
    Complex(double r, double i) {
        this.real = r;
        this.imaginary = i;
    }

    // Method to add two complex numbers
    Complex add(Complex other) {
        return new Complex(this.real + other.real, this.imaginary + other.imaginary);
    }

    // Method to subtract two complex numbers
    Complex subtract(Complex other) {
        return new Complex(this.real - other.real, this.imaginary - other.imaginary);
    }

    // Method to calculate magnitude
    double magnitude() {
        return Math.sqrt(real * real + imaginary * imaginary);
    }

    // Display in a + bi format
    void display() {
        if (imaginary >= 0)
            System.out.println(real + " + " + imaginary + "i");
        else
            System.out.println(real + " - " + Math.abs(imaginary) + "i");
    }
}

public class Dcomplex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input for first complex number
        System.out.print("Enter the real part of first complex number: ");
        double r1 = sc.nextDouble();
        System.out.print("Enter the imaginary part of first complex number: ");
        double i1 = sc.nextDouble();

        // Input for second complex number
        System.out.print("Enter the real part of second complex number: ");
        double r2 = sc.nextDouble();
        System.out.print("Enter the imaginary part of second complex number: ");
        double i2 = sc.nextDouble();

        // Creating complex number objects
        Complex c1 = new Complex(r1, i1);
        Complex c2 = new Complex(r2, i2);

        // Addition
        Complex sum = c1.add(c2);
        System.out.print("Sum: ");
        sum.display();

        // Subtraction
        Complex difference = c1.subtract(c2);
        System.out.print("Difference: ");
        difference.display();

        // Magnitude of both
        System.out.println("Magnitude of first complex number: " + c1.magnitude());
        System.out.println("Magnitude of second complex number: " + c2.magnitude());
    }
}
