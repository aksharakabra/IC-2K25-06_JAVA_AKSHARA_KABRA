//Taking input from user
import java.util.Scanner;
class Input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name = sc.nextLine();
        System.out.println("Hello, " + name + "!");
        System.out.println("Enter two numbers: ");
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int sum = n1 + n2;
        System.out.println("The sum of " + n1 + " and " + n2 + " is: " + sum);
    }
}

// output->
// javac Input.java

// java Input
// Enter your name:
// akshara
// Hello, akshara!
// Enter two numbers:
// 12
// 23
// The sum of 12 and 23 is: 35
