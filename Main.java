public class Main {

    public static void main(String[] args ) {
        // primitive data types
    //   byte age = 12;
    //   int phonee = 3434684;
    //   long phone2 = 38478954894578479L;
    //     float pi = 3.14F;
    //     double e = 2.718281828459045;
    //     char initial = 'A';
    //     boolean isJavaFun = true;


        // non primitive data types
        String name = "wuebde";
        System.out.println(name.length());
        System.out.println(name.charAt(0));
    }
}


// Primitive Data Types 
 //byte - 1 [-128 to 127]
        //short - 2
        //int - 4 1,2,3,
        //long - 8
        //float - 4 3.14
        //double - 8
        //char - 2 a,b,c,d
        //boolean - 1 true/false


//public → JVM can access it.
// static → JVM can run it without making an object.
// void → It returns nothing.
// main → Special entry point name.
// (String[] args) → Receives command-line arguments.


// JDK = JRE + Development Tools
// JRE = JVM + Libraries
// JVM = Runs the bytecode


// diff between String literal and String object
// A string literal is text in quotes like "Hello" that Java stores in a shared String Pool for reuse, while using new String("Hello") creates a brand‑new String object even if an identical one already exists.
// String pool is a special memory region where Java stores string literals for efficient memory usage.
// String is immutable, meaning once created, its value cannot be changed. Any modification creates a new String object.
// String is a class in Java, so it is a non-primitive data type.
// String is used to represent a sequence of characters, like words or sentences.
//Literals are typically faster and lighter because they reuse existing objects.