
import java.util.Scanner;

public class in {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        System.out.println("Your age is: " + age);
  

        System.out.print("Enter your name: ");
        String name = sc.next(); // for single word
        System.out.println("Your name is: " + name);


        System.out.print("Enter your full name: ");
        sc.nextLine(); // to consume the leftover newline character
        String fullName = sc.nextLine(); // for full name
        System.out.println("Your full name is: " + fullName);

    }
}



/*Scanner → class
sc → reference variable (object name)
= → assignment
new → creates object
Scanner(...) → constructor
System.in → standard input (keyboard) */