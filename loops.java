public class loops {

    public static void main(String[] args) {
        // for loop
        for (int i = 1; i <= 5; i++) {
            System.out.println("Iteration " + i);
        }

        // while loop
        int j = 1;
        while (j <= 5) {
            System.out.println("Iteration " + j);
            j++;
        }

        // do-while loop
        int k = 1;
        do {
            System.out.println("Iteration " + k);
            k++;
        } while (k <= 5);
    } 
}

// taking input untill user enters a negative number
/*Scanner sc = new Scanner(System.in);
int number = 0;

do {
    System.out.println("input a number");
    number = sc.nextInt();
    System.out.print("here is your number : ");
    System.out.println(number);
} while(number >= 0);
 */



 // break and continue statement
// int i = 0;
// while(true) {
//     System.out.println(i);
//     i = i + 1;
//     if(i > 5) {
//         break;
//     }
// }



// int i = 0;
// while(true) {
//     System.out.println(i);
//     if(i == 5) 
//     i = i + 1; 
//         continue;
//     
// }
