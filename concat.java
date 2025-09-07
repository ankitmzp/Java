public class concat {
    public static void main(String[] args) {
        String firstName = "sdjh";
        String lastName = "awk ";
        String fullName = firstName + " " + lastName;
        System.out.println(fullName);

String name = "ubecds";
System.out.println(name.toUpperCase());
System.out.println(name.toLowerCase());
System.out.println(name.indexOf('c'));
System.out.println((name.charAt(2)));

System.out.println(name.replace('b', 'a')); // only first b will be replaced
// it doesnt changes the main string just creates a new string 
System.out.println(name.replace("be", "ae")); // all be will be replaced
System.out.println(name.substring(1,4));

System.out.println(name.contains("ec"));

System.out.println(name.equals("ubecds"));


String hj = "Ankit Maurya";
System.out.println(hj.substring(0,5));
// 0 is included biut 5 is not included
System.out.println(hj.startsWith("Ank"));
System.out.println(hj.trim());

/* The trim() method in Java removes:
Leading spaces (before text)
Trailing spaces (after text) */

    }}