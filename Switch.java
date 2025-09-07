public class Switch {
   // days of week
   public static void main(String[] args) {
       int day = 5;
       String dayName;
       switch (day) {
           case 1:
               dayName = "Monday";
               break;
           case 2:
               dayName = "Tuesday";
               break;
           case 3:
               dayName = "Wednesday";
               break;
           case 4:
               dayName = "Thursday";
               break;
           case 5:
               dayName = "Friday";
               break;
           case 6:
               dayName = "Saturday";
               break;
           case 7:
               dayName = "Sunday";
               break;
           default:
               dayName = "Invalid day";
       }
       System.out.println("Day " + day + " is " + dayName);
   } 
}




// calculator in java using switch case
/*import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter first number:");
        double num1 = scanner.nextDouble();
        
        System.out.println("Enter second number:");
        double num2 = scanner.nextDouble();
        
        System.out.println("Choose operation (+, -, *, /):");
        char operator = scanner.next().charAt(0);
        
        double result;

        switch (operator) {
            case '+': result = num1 + num2; break;
            case '-': result = num1 - num2; break;
            case '*': result = num1 * num2; break;
            case '/':
                if (num2 == 0) {
                    System.out.println("Error: Division by zero not allowed.");
                    scanner.close();
                    return;
                }
                result = num1 / num2; break;
            default:
                System.out.println("Invalid operator");
                scanner.close();
                return;
        }
        
        System.out.println("Result: " + result);
        scanner.close();
    }
}
 */