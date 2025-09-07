public class ifelse {
  public static void main(String[] args) {
    int age = 18;
    if (age >= 18) {
      System.out.println("You are an adult.");
    } else {
      System.out.println("You are a minor.");
    }

    int number = 7;
    if (number % 2 == 0) {
      System.out.println(number + " is even.");
    } else {
      System.out.println(number + " is odd.");
    }

    int marks = 85;
    if (marks >= 90) {
      System.out.println("Grade: A");
    } else if (marks >= 80) {
      System.out.println("Grade: B");
    } else if (marks >= 70) {
      System.out.println("Grade: C");
    } else if (marks >= 60) {
      System.out.println("Grade: D");
    } else {
      System.out.println("Grade: F");
    }

//logical operators
boolean isAdult = false;
// if(isAdult == true) // if(isAdult) // ye bhi likh skte hai
if(!isAdult) // not operator
    System.out.println("not adult");
else
    System.out.println("is adult");




  }  
}



/*Arithmetic Operators	Perform mathematical calculations like addition, subtraction, multiplication, division, modulus.
Assignment Operators	Used to assign values to variables (e.g., =, +=, -=).
Relational Operators	Compare two values and return true/false (e.g., ==, !=, >, <, >=, <=).
Logical Operators	Combine boolean expressions (e.g., &&,
Unary Operators	Operate on a single operand (e.g., ++, --, +, -, !).
Bitwise Operators	Perform bit-level operations (e.g., &,
Shift Operators	Shift bits left or right (e.g., <<, >>, >>>).
Ternary Operator	Conditional operator, shorthand for if-else (?:).
instanceof Operator	Tests if an object is an instance of a class. */